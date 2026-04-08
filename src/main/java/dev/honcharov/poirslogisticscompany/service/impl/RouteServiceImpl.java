package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateRouteRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.RouteSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.response.RouteResponse;
import dev.honcharov.poirslogisticscompany.entity.*;
import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;
import dev.honcharov.poirslogisticscompany.exception.AlreadyExistsException;
import dev.honcharov.poirslogisticscompany.exception.CannotDeleteException;
import dev.honcharov.poirslogisticscompany.exception.CannotUpdateException;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.RouteMapper;
import dev.honcharov.poirslogisticscompany.repository.RoadRepository;
import dev.honcharov.poirslogisticscompany.repository.RouteRepository;
import dev.honcharov.poirslogisticscompany.repository.ShipmentRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.repository.specification.RouteSpecificationBuilder;
import dev.honcharov.poirslogisticscompany.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final WarehouseRepository warehouseRepository;
    private final RouteRepository routeRepository;
    private final ShipmentRepository shipmentRepository;
    private final RoadRepository roadRepository;
    private final RouteMapper routeMapper;
    private final RouteSpecificationBuilder specificationBuilder;

    @Override
    public List<RouteResponse> findAll() {
        return routeRepository.findAll().stream()
                .map(routeMapper::toResponse)
                .toList();
    }

    @Override
    public Page<RouteResponse> findAll(RouteSearchRequest searchRequest, Pageable pageable) {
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
        Route route = Route.builder()
                .stops(new ArrayList<>())
                .build();

        List<RouteStop> routeStops = dto.routeStops().stream()
                .map(rs -> {
                    Warehouse warehouse = warehouseRepository.findById(rs.warehouseId())
                            .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + rs.warehouseId()));

                    return RouteStop.builder()
                            .stopOrder(rs.stopOrder())
                            .warehouse(warehouse)
                            .route(route)
                            .build();
                })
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

    private boolean areRoutesIdentical(List<RouteStop> route1, List<RouteStop> route2) {
        if (route1.size() != route2.size()) {
            return false;
        }

        for (int i = 0; i < route1.size(); i++) {
            RouteStop stop1 = route1.get(i);
            RouteStop stop2 = route2.get(i);

            if (stop1.getStopOrder() != stop2.getStopOrder() ||
                    !stop1.getWarehouse().getId().equals(stop2.getWarehouse().getId())) {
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

        List<Shipment> shipments = shipmentRepository.findByRouteId(id);

        if (hasActiveShipments(shipments)) {
            throw new CannotDeleteException("Cannot delete route with active shipments");
        }

        routeRepository.delete(route);
    }

    private boolean hasActiveShipments(List<Shipment> shipments) {
        return shipments.stream()
                .anyMatch(s -> s.getShipmentStatus() != ShipmentStatus.CLOSED);
    }

    @Override
    @Transactional
    public RouteResponse optimizeRoute(Long id) {
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Route not found with id: " + id));

        List<Shipment> shipments = shipmentRepository.findByRouteId(id);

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

        OperatedCities startCity = firstStop.getWarehouse().getCity();
        OperatedCities endCity = lastStop.getWarehouse().getCity();

        if (startCity == endCity) {
            return routeMapper.toResponse(route);
        }

        List<Road> allRoads = roadRepository.findAll();
        Map<OperatedCities, Double> distances = new HashMap<>();
        Map<OperatedCities, OperatedCities> previousCity = new HashMap<>();
        
        Set<OperatedCities> allCities = allRoads.stream()
                .flatMap(r -> java.util.stream.Stream.of(r.getFrom(), r.getTo()))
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

        List<Warehouse> allWarehouses = warehouseRepository.findAll();
        route.getStops().clear();
        int order = 1;

        for (int i = 0; i < optimalPathCities.size(); i++) {
            OperatedCities city = optimalPathCities.get(i);
            Warehouse warehouse;
            if (i == 0) {
                warehouse = firstStop.getWarehouse();
            } else if (i == optimalPathCities.size() - 1) {
                warehouse = lastStop.getWarehouse();
            } else {
                warehouse = allWarehouses.stream()
                        .filter(w -> w.getCity() == city)
                        .findFirst()
                        .orElse(null);
            }
            
            if (warehouse == null) {
                continue;
            }
            
            RouteStop newStop = RouteStop.builder()
                    .route(route)
                    .warehouse(warehouse)
                    .stopOrder(order++)
                    .build();
            route.getStops().add(newStop);
        }

        routeRepository.save(route);

        return routeMapper.toResponse(route);
    }
}
