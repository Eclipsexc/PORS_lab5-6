package dev.honcharov.poirslogisticscompany.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateTransportRequest(

        @NotBlank(message = "Registration number is required")
        @Pattern(regexp = "^[A-Z0-9\\- ]{2,15}$", message = "Invalid registration number format")
        String registrationNumber,

        @NotNull(message = "Current warehouse id is required")
        Long currentWarehouseId
) {}
