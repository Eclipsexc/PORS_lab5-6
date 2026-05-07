package dev.honcharov.warehouse.dto.request.update;

import dev.honcharov.warehouse.entity.enums.OperatedCities;
import dev.honcharov.warehouse.entity.enums.ShipmentType;

import java.util.Map;

public record UpdateWarehouseRequest(
        OperatedCities city,
        Map<ShipmentType, Integer> capacity
) {
}
