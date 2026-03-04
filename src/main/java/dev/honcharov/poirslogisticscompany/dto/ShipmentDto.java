package dev.honcharov.poirslogisticscompany.dto;

import dev.honcharov.poirslogisticscompany.model.Status;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record ShipmentDto(

        @NotNull(message = "ID клієнта є обов'язковим")
        Long clientId,

        @NotNull(message = "Статус відправлення є обов'язковим")
        Status status,

        Long currentWarehouseId,

        @NotNull(message = "Адреса доставки є обов'язковою")
        @Valid
        AddressDto deliveryAddress
) {}
