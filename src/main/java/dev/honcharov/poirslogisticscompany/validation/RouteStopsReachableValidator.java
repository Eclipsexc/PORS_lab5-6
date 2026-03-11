package dev.honcharov.poirslogisticscompany.validation;

import dev.honcharov.poirslogisticscompany.dto.request.CreateRouteStopRequest;
import dev.honcharov.poirslogisticscompany.dto.request.CreateShipmentRequest;
import dev.honcharov.poirslogisticscompany.entity.OperatedCities;
import dev.honcharov.poirslogisticscompany.entity.Road;
import dev.honcharov.poirslogisticscompany.entity.Warehouse;
import dev.honcharov.poirslogisticscompany.repository.CityGraphRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@RequiredArgsConstructor
public class RouteStopsReachableValidator
        implements ConstraintValidator<RouteStopsReachable, CreateShipmentRequest> {

    private final WarehouseRepository warehouseRepository;
    private final CityGraphRepository cityGraphRepository;

    @Override
    public boolean isValid(
            CreateShipmentRequest request,
            ConstraintValidatorContext context
    ) {
        List<CreateRouteStopRequest> routeStops = request.routeStops();

        if (routeStops == null || routeStops.size() < 2) return true;

        List<CreateRouteStopRequest> sorted = routeStops.stream()
                .sorted(Comparator.comparingInt(CreateRouteStopRequest::stopOrder))
                .toList();

        for (int i = 0; i < sorted.size() - 1; i++) {
            CreateRouteStopRequest current = sorted.get(i);
            CreateRouteStopRequest next = sorted.get(i + 1);

            OperatedCities fromCity = warehouseRepository.findById(current.warehouseId())
                    .map(Warehouse::getCity)
                    .orElse(null);

            OperatedCities toCity = warehouseRepository.findById(next.warehouseId())
                    .map(Warehouse::getCity)
                    .orElse(null);

            if (fromCity == null || toCity == null) continue;

            if (!isReachable(fromCity, toCity)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                        String.format("No path exists from %s (stop %d) to %s (stop %d)",
                                fromCity, current.stopOrder(), toCity, next.stopOrder())
                ).addConstraintViolation();
                return false;
            }
        }

        return true;
    }

    private boolean isReachable(
            OperatedCities from,
            OperatedCities to
    ) {
        if (from == to) return true;

        Set<OperatedCities> visited = new HashSet<>();
        Queue<OperatedCities> queue = new LinkedList<>();

        queue.add(from);
        visited.add(from);

        while (!queue.isEmpty()) {
            OperatedCities current = queue.poll();
            List<Road> roads = cityGraphRepository.findListOfRoadsByOperatedCities(current);

            if (roads == null) continue;

            for (Road road : roads) {
                OperatedCities neighbor = road.getTo();
                if (neighbor == to) return true;
                if (visited.add(neighbor)) {
                    queue.add(neighbor);
                }
            }
        }

        return false;
    }
}