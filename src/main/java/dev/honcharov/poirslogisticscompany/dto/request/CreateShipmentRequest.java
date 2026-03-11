package dev.honcharov.poirslogisticscompany.dto.request;

import dev.honcharov.poirslogisticscompany.validation.ConsecutiveStopOrder;
import dev.honcharov.poirslogisticscompany.validation.RouteStopsReachable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

@RouteStopsReachable
public record CreateShipmentRequest(

        @NotNull(message = "Receiver ID is required")
        Long receiverId,

        @NotNull(message = "Sender ID is required")
        Long senderId,

        @NotNull(message = "List of route stops is required")
        @Size(min = 2, message = "Route should include at least 2 stops: start and end")
        @ConsecutiveStopOrder
        @Valid
        List<CreateRouteStopRequest> routeStops
) {}
