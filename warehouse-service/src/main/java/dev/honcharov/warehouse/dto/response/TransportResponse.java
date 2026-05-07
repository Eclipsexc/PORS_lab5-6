package dev.honcharov.warehouse.dto.response;

import dev.honcharov.warehouse.entity.enums.ShipmentType;

import java.util.Map;

public record TransportResponse(
        String registrationNumber,
        Long currentWarehouseId,
        Map<ShipmentType, Integer> loadCapacity
) {
}
