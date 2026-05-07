package dev.honcharov.warehouse.dto.response;

import dev.honcharov.warehouse.entity.enums.ShipmentStatus;
import dev.honcharov.warehouse.entity.enums.ShipmentType;

import java.util.UUID;

public record ShipmentResponse(
        UUID shipmentUUID,
        Long receiverClientId,
        Long senderClientId,
        ShipmentStatus shipmentStatus,
        Long routeId,
        Long currentWarehouseId,
        String currentTransportRegistrationNumber,
        Long nextWarehouseId,
        ShipmentType type
) {
}
