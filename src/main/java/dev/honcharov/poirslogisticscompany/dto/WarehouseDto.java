package dev.honcharov.poirslogisticscompany.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record WarehouseDto(

        @NotNull(message = "Адреса складу є обов'язковою")
        @Valid
        AddressDto address
) {}
