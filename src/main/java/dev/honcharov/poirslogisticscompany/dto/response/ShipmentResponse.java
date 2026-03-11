package dev.honcharov.poirslogisticscompany.dto.response;

import dev.honcharov.poirslogisticscompany.entity.Status;

import java.util.UUID;

public record ShipmentResponse(
        UUID shipmentUUID,
        Long receiverClientId,
        Long senderClientId,
        Status status,
        RouteResponse route,
        Long currentWarehouseId,
        String currentTransportRegistrationNumber,
        Long nextWarehouseId
) {
}
