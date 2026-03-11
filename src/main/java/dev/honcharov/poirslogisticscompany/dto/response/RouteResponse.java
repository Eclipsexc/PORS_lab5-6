package dev.honcharov.poirslogisticscompany.dto.response;

import java.util.List;

public record RouteResponse(
        List<RouteStopResponse> routeStops
) {
}
