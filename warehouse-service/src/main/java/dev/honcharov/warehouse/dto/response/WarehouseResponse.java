package dev.honcharov.warehouse.dto.response;

import dev.honcharov.warehouse.entity.enums.OperatedCities;
import dev.honcharov.warehouse.entity.enums.ShipmentType;

import java.io.Serializable;
import java.util.Map;

public record WarehouseResponse(
        Long id,
        OperatedCities city,
        Map<ShipmentType, Integer> capacity
) implements Serializable {
}
