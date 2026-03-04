package dev.honcharov.poirslogisticscompany.dto;

import dev.honcharov.poirslogisticscompany.model.TransportType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record TransportDto(

        @NotBlank(message = "Реєстраційний номер є обов'язковим")
        @Pattern(regexp = "^[A-Z0-9\\- ]{2,15}$", message = "Невірний формат реєстраційного номера")
        String registrationNumber,

        Long currentWarehouseId,

        @NotNull(message = "Тип транспорту є обов'язковим")
        TransportType type
) {}
