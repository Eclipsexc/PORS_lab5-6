package dev.honcharov.shipment.dto.response;

import java.util.List;

public record RouteResponse(Long id, List<RouteStopResponse> routeStops) {
}
