package dev.honcharov.poirslogisticscompany.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record RouteDto(

        @NotNull(message = "ID відправлення є обов'язковим")
        UUID shipmentUUID,

        @NotEmpty(message = "Маршрут повинен містити хоча б один склад")
        List<Long> warehouseIds
) {}
