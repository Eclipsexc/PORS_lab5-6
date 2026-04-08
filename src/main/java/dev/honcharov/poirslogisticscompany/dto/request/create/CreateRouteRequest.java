package dev.honcharov.poirslogisticscompany.dto.request.create;

import dev.honcharov.poirslogisticscompany.validation.ConsecutiveStopOrder;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateRouteRequest(

        @NotNull(message = "List of route stops is required")
        @Size(min = 2, message = "Route should include at least 2 stops: start and end")
        @ConsecutiveStopOrder
        @Valid
        List<CreateRouteStopRequest> routeStops
) {}
