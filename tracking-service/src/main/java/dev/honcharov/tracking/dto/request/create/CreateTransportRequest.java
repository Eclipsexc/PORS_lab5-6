package dev.honcharov.tracking.dto.request.create;

import dev.honcharov.tracking.entity.enums.ShipmentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.Map;

public record CreateTransportRequest(
        @NotBlank @Pattern(regexp = "[A-Z0-9\\- ]{2,15}") String registrationNumber,
        @NotNull @NotEmpty Map<ShipmentType, Integer> loadCapacity,
        @NotNull Long currentWarehouseId
) {
}
