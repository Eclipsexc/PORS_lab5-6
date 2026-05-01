package dev.honcharov.routing.service.impl;

import dev.honcharov.routing.client.ShipmentServiceClient;
import dev.honcharov.routing.client.WarehouseServiceClient;
import dev.honcharov.routing.dto.request.create.CreateRouteRequest;
import dev.honcharov.routing.dto.request.search.RouteSearchRequest;
import dev.honcharov.routing.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.routing.dto.response.RouteResponse;
import dev.honcharov.routing.dto.response.ShipmentResponse;
import dev.honcharov.routing.dto.response.WarehouseResponse;
import dev.honcharov.routing.entity.Road;
import dev.honcharov.routing.entity.Route;
import dev.honcharov.routing.entity.RouteStop;
import dev.honcharov.routing.entity.enums.OperatedCities;
import dev.honcharov.routing.exception.AlreadyExistsException;
import dev.honcharov.routing.exception.CannotDeleteException;
import dev.honcharov.routing.exception.CannotUpdateException;
import dev.honcharov.routing.exception.NotFoundException;
import dev.honcharov.routing.mapper.RouteMapper;
import dev.honcharov.routing.repository.RoadRepository;
import dev.honcharov.routing.repository.RouteRepository;
import dev.honcharov.routing.repository.specification.RouteSpecificationBuilder;
import dev.honcharov.routing.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;
    private final RoadRepository roadRepository;
    private final RouteMapper routeMapper;
    private final RouteSpecificationBuilder specificationBuilder;
    private final WarehouseServiceClient warehouseServiceClient;
    private final ShipmentServiceClient shipmentServiceClient;

    @Override
    public List<RouteResponse> findAll() {
        return routeRepository.findAll().stream()
                .map(routeMapper::toResponse)
                .toList();
    }

    @Override
    public Page<RouteResponse> findAll(
            RouteSearchRequest searchRequest,
            Pageable pageable
    ) {
        Specification<Route> spec = specificationBuilder.build(searchRequest);
        return routeRepository.findAll(spec, pageable)
                .map(routeMapper::toResponse);
    }

    @Override
    public RouteResponse findById(Long id) {
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Route not found with id: " + id));
        return routeMapper.toResponse(route);
    }

    @Override
    @Transactional
    public RouteResponse create(CreateRouteRequest dto) {
        dto.routeStops().forEach(rs -> warehouseServiceClient.findById(rs.warehouseId()));

        Route route = Route.builder()
                .stops(new ArrayList<>())
                .build();

        List<RouteStop> routeStops = dto.routeStops().stream()
                .map(rs -> RouteStop.builder()
                        .stopOrder(rs.stopOrder())
                        .warehouseId(rs.warehouseId())
                        .route(route)
                        .build())
                .toList();

        checkIfRouteUnique(routeStops);

        route.getStops().addAll(routeStops);

        return routeMapper.toResponse(routeRepository.save(route));
    }

    private void checkIfRouteUnique(List<RouteStop> routeStops) {
        boolean routeExists = routeRepository.findAll().stream()
                .anyMatch(existingRoute -> areRoutesIdentical(existingRoute.getStops(), routeStops));

        if (routeExists) {
            throw new AlreadyExistsException("Route with identical stops already exists");
        }
    }

    private boolean areRoutesIdentical(
            List<RouteStop> route1,
            List<RouteStop> route2
    ) {
        if (route1.size() != route2.size()) {
            return false;
        }

        for (int i = 0; i < route1.size(); i++) {
            RouteStop stop1 = route1.get(i);
            RouteStop stop2 = route2.get(i);

            if (stop1.getStopOrder() != stop2.getStopOrder() ||
                    !stop1.getWarehouseId().equals(stop2.getWarehouseId())) {
                return false;
            }
        }

        return true;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Route not found with id: " + id));

        List<ShipmentResponse> shipments = shipmentServiceClient
                .findAll(new ShipmentSearchRequest(id))
                .getContent();

        if (hasActiveShipments(shipments)) {
            throw new CannotDeleteException("Cannot delete route with active shipments");
        }

        routeRepository.delete(route);
    }

    private boolean hasActiveShipments(List<ShipmentResponse> shipments) {
        return shipments.stream()
                .anyMatch(s -> !"CLOSED".equals(s.shipmentStatus()));
    }

    @Override
    @Transactional
    public RouteResponse optimizeRoute(Long id) {
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Route not found with id: " + id));

        List<ShipmentResponse> shipments = shipmentServiceClient
                .findAll(new ShipmentSearchRequest(id))
                .getContent();

        if (hasActiveShipments(shipments)) {
            throw new CannotUpdateException("Cannot optimize route with active shipments");
        }

        List<RouteStop> stops = route.getStops().stream()
                .sorted(Comparator.comparingInt(RouteStop::getStopOrder))
                .toList();

        if (stops.size() < 2) {
            return routeMapper.toResponse(route);
        }

        RouteStop firstStop = stops.getFirst();
        RouteStop lastStop = stops.getLast();

        WarehouseResponse firstWarehouse = warehouseServiceClient.findById(firstStop.getWarehouseId());
        WarehouseResponse lastWarehouse = warehouseServiceClient.findById(lastStop.getWarehouseId());

        OperatedCities startCity = firstWarehouse.city();
        OperatedCities endCity = lastWarehouse.city();

        if (startCity == endCity) {
            return routeMapper.toResponse(route);
        }

        List<Road> allRoads = roadRepository.findAll();
        Map<OperatedCities, Double> distances = new HashMap<>();
        Map<OperatedCities, OperatedCities> previousCity = new HashMap<>();

        Set<OperatedCities> allCities = allRoads.stream()
                .flatMap(r -> Stream.of(r.getFrom(), r.getTo()))
                .collect(Collectors.toSet());

        for (OperatedCities city : allCities) {
            distances.put(city, Double.MAX_VALUE);
        }
        distances.put(startCity, 0.0);

        PriorityQueue<OperatedCities> queue = new PriorityQueue<>(Comparator.comparingDouble(distances::get));
        queue.add(startCity);

        Set<OperatedCities> visited = new HashSet<>();

        while (!queue.isEmpty()) {
            OperatedCities currentCity = queue.poll();
            if (!visited.add(currentCity)) {
                continue;
            }

            if (currentCity == endCity) {
                break;
            }

            List<Road> adjacentRoads = allRoads.stream()
                    .filter(r -> r.getFrom() == currentCity)
                    .toList();

            for (Road road : adjacentRoads) {
                OperatedCities neighbor = road.getTo();
                double newDistance = distances.get(currentCity) + road.getDistanceInKilometers();
                if (newDistance < distances.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    distances.put(neighbor, newDistance);
                    previousCity.put(neighbor, currentCity);
                    queue.add(neighbor);
                }
            }
        }

        if (!previousCity.containsKey(endCity)) {
            throw new IllegalArgumentException("Cannot find a connected path from start to end warehouse.");
        }

        List<OperatedCities> optimalPathCities = new ArrayList<>();
        OperatedCities current = endCity;
        while (current != null) {
            optimalPathCities.add(current);
            current = previousCity.get(current);
        }
        Collections.reverse(optimalPathCities);

        List<WarehouseResponse> allWarehouses = warehouseServiceClient.findAll();
        route.getStops().clear();
        int order = 1;

        for (int i = 0; i < optimalPathCities.size(); i++) {
            OperatedCities city = optimalPathCities.get(i);
            Long warehouseId;

            if (i == 0) {
                warehouseId = firstStop.getWarehouseId();
            } else if (i == optimalPathCities.size() - 1) {
                warehouseId = lastStop.getWarehouseId();
            } else {
                warehouseId = allWarehouses.stream()
                        .filter(w -> w.city() == city)
                        .map(WarehouseResponse::id)
                        .findFirst()
                        .orElse(null);
            }

            if (warehouseId == null) {
                continue;
            }

            RouteStop newStop = RouteStop.builder()
                    .route(route)
                    .warehouseId(warehouseId)
                    .stopOrder(order++)
                    .build();
            route.getStops().add(newStop);
        }

        routeRepository.save(route);

        return routeMapper.toResponse(route);
    }
}
