package dev.honcharov.poirslogisticscompany.dto.request.create;

import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record CreateWarehouseRequest(

        @NotNull(message = "Operated city required")
        OperatedCities city,

        @NotNull(message = "Capacity is required")
        @NotEmpty(message = "Capacity cannot be empty")
        Map<ShipmentType, Integer> capacity

) {}
