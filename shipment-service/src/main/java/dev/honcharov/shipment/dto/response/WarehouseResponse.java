package dev.honcharov.shipment.dto.response;

import dev.honcharov.shipment.entity.enums.OperatedCities;
import dev.honcharov.shipment.entity.enums.ShipmentType;

import java.util.Map;

public record WarehouseResponse(
        Long id,
        OperatedCities city,
        Map<ShipmentType, Integer> capacity
) {
}
