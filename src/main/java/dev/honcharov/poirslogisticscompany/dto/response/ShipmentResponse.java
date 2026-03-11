package dev.honcharov.poirslogisticscompany.dto.response;

import dev.honcharov.poirslogisticscompany.model.Status;

import java.util.UUID;

public record ShipmentResponse(
        UUID shipmentUUID,
        Long clientId,
        Status status,
        RouteResponse route,
        Long currentWarehouseId,
        String currentTransportRegistrationNumber,
        Long nextWarehouseId
) {
}
