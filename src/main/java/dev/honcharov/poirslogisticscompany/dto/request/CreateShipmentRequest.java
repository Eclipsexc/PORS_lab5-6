package dev.honcharov.poirslogisticscompany.dto.request;

import dev.honcharov.poirslogisticscompany.validation.ConsecutiveStopOrder;
import dev.honcharov.poirslogisticscompany.validation.RouteStopsReachable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@RouteStopsReachable
public record CreateShipmentRequest(

        @NotNull(message = "Receiver ID is required")
        Long receiverClientId,

        @NotNull(message = "Sender ID is required")
        Long senderClientId,

        @NotNull(message = "List of route stops is required")
        @ConsecutiveStopOrder
        @Valid
        List<CreateRouteStopRequest> routeStops
) {}
