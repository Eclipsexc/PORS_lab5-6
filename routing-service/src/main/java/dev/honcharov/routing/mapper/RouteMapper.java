package dev.honcharov.routing.mapper;

import dev.honcharov.routing.dto.response.RouteResponse;
import dev.honcharov.routing.dto.response.RouteStopResponse;
import dev.honcharov.routing.entity.Route;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RouteMapper {

    public RouteResponse toResponse(Route route) {
        List<RouteStopResponse> routeStopResponses = route.getStops()
                .stream()
                .map(rs -> new RouteStopResponse(rs.getStopOrder(), rs.getWarehouseId()))
                .toList();
        return new RouteResponse(route.getId(), routeStopResponses);
    }
}
