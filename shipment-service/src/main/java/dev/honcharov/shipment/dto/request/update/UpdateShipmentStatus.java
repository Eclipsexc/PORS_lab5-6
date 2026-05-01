package dev.honcharov.shipment.dto.request.update;

import dev.honcharov.shipment.entity.enums.ShipmentStatus;

public record UpdateShipmentStatus(ShipmentStatus status) {
}
