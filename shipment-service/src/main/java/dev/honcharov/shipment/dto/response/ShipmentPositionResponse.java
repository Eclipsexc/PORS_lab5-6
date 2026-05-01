package dev.honcharov.shipment.dto.response;

import dev.honcharov.shipment.entity.enums.ShipmentStatus;

public record ShipmentPositionResponse(
        Long currentWarehouseId,
        String currentTransportRegistrationNumber,
        ShipmentStatus status
) {
}
