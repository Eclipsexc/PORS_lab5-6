package dev.honcharov.poirslogisticscompany.dto.request;

import dev.honcharov.poirslogisticscompany.model.Status;
import dev.honcharov.poirslogisticscompany.validation.ConsecutiveStopOrder;
import dev.honcharov.poirslogisticscompany.validation.RouteStopsReachable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@RouteStopsReachable
public record CreateShipmentRequest(

        @NotNull(message = "Client ID is required")
        Long clientId,

        @NotNull(message = "Shipment status is required")
        Status status,

        @NotNull(message = "List of route stops is required")
        @ConsecutiveStopOrder
        @Valid
        List<CreateRouteStopRequest> routeStops
) {}
