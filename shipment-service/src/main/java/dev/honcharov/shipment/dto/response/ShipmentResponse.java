package dev.honcharov.shipment.dto.response;

import dev.honcharov.shipment.entity.enums.ShipmentStatus;
import dev.honcharov.shipment.entity.enums.ShipmentType;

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
