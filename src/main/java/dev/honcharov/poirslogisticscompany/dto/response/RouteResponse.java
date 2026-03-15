package dev.honcharov.poirslogisticscompany.dto.response;

import java.util.List;

public record RouteResponse(
        Long id,
        List<RouteStopResponse> routeStops
) {
}
