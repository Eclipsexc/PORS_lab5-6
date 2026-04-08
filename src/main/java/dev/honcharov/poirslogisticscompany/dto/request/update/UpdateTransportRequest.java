package dev.honcharov.poirslogisticscompany.dto.request.update;

import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record UpdateTransportRequest(

        @NotNull(message = "Load capacity is required")
        @NotEmpty(message = "Load capacity cannot be empty")
        Map<ShipmentType, Integer> loadCapacity
) {
}
