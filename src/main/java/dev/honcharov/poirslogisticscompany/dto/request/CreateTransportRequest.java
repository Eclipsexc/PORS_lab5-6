package dev.honcharov.poirslogisticscompany.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreateTransportRequest(

        @NotBlank(message = "Registration number is required")
        @Pattern(regexp = "^[A-Z0-9\\- ]{2,15}$", message = "Invalid registration number format")
        String registrationNumber,

        @DecimalMin(value = "500.00", message = "Min load capacity weight is 500 kg (0.5 tons)")
        @DecimalMax(value = "25000.0", message = "Mac load capacity weight is 25000 kg (25 tons)")
        double overallLoadCapacityInKg
) {}
