package dev.honcharov.poirslogisticscompany.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record CreateShipmentRequest(

        @NotNull(message = "Receiver ID is required")
        Long receiverId,

        @NotNull(message = "Sender ID is required")
        Long senderId,

        @NotNull(message = "Route ID is required")
        Long routeId,

        @DecimalMin(value = "0.02", message = "Shipments min weight is 0.02 kg")
        @DecimalMax(value = "1000.0", message = "Shipments max weight is 1000 kg")
        Double weightInKg
) {}
