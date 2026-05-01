package dev.honcharov.tracking.dto.request.update;

import dev.honcharov.tracking.entity.enums.ShipmentType;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record UpdateTransportRequest(
        @NotNull @NotEmpty Map<ShipmentType, Integer> loadCapacity
) {
}
