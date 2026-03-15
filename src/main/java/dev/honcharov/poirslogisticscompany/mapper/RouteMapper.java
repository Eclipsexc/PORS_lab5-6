package dev.honcharov.poirslogisticscompany.mapper;

import dev.honcharov.poirslogisticscompany.dto.response.RouteResponse;
import dev.honcharov.poirslogisticscompany.dto.response.RouteStopResponse;
import dev.honcharov.poirslogisticscompany.entity.Route;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RouteMapper {

    public RouteResponse toResponse(Route route) {
        List<RouteStopResponse> routeStopResponses = route.getStops()
                .stream()
                .map(rs -> new RouteStopResponse(rs.getStopOrder(), rs.getWarehouse().getId()))
                .toList();
        return new RouteResponse(route.getId(), routeStopResponses);
    }
}
