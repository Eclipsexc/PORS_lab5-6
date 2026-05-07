package dev.honcharov.warehouse.dto.request.create;

import dev.honcharov.warehouse.entity.enums.OperatedCities;
import dev.honcharov.warehouse.entity.enums.ShipmentType;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record CreateWarehouseRequest(
        @NotNull OperatedCities city,
        @NotNull @NotEmpty Map<ShipmentType, Integer> capacity
) {
}
