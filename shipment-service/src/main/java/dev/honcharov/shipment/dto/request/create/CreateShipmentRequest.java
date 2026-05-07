package dev.honcharov.shipment.dto.request.create;

import dev.honcharov.shipment.entity.enums.ShipmentType;
import jakarta.validation.constraints.NotNull;

public record CreateShipmentRequest(
        @NotNull Long receiverId,
        @NotNull Long senderId,
        @NotNull Long routeId,
        @NotNull ShipmentType type
) {
}
