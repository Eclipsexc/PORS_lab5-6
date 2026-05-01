package dev.honcharov.tracking.dto.response;

import dev.honcharov.tracking.entity.enums.OperatedCities;
import dev.honcharov.tracking.entity.enums.ShipmentType;

import java.util.Map;

public record WarehouseResponse(
        Long id,
        OperatedCities city,
        Map<ShipmentType, Integer> capacity
) {
}
