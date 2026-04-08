package dev.honcharov.poirslogisticscompany.dto.request.create;

import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import jakarta.validation.constraints.NotNull;

public record CreateShipmentRequest(

        @NotNull(message = "Receiver ID is required")
        Long receiverId,

        @NotNull(message = "Sender ID is required")
        Long senderId,

        @NotNull(message = "Route ID is required")
        Long routeId,

        @NotNull(message = "Type is required")
        ShipmentType type
) {}
