package dev.honcharov.poirslogisticscompany.dto.request.create;

import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.Map;

public record CreateTransportRequest(

        @NotBlank(message = "Registration number is required")
        @Pattern(regexp = "^[A-Z0-9\\- ]{2,15}$", message = "Invalid registration number format")
        String registrationNumber,

        @NotNull(message = "Load capacity is required")
        @NotEmpty(message = "Load capacity cannot be empty")
        Map<ShipmentType, Integer> loadCapacity,

        @NotNull(message = "Current warehouse ID is required")
        Long currentWarehouseId
) {}
