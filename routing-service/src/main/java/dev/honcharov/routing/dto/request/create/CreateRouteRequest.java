package dev.honcharov.routing.dto.request.create;

import dev.honcharov.routing.validation.ConsecutiveStopOrder;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateRouteRequest(
        @Valid
        @Size(min = 2, message = "Route must have at least 2 stops")
        @ConsecutiveStopOrder
        List<CreateRouteStopRequest> routeStops
) {
}
