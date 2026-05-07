package dev.honcharov.tracking.dto.response;

import dev.honcharov.tracking.entity.enums.ShipmentType;

import java.util.Map;

public record TransportResponse(
        String registrationNumber,
        Long currentWarehouseId,
        Map<ShipmentType, Integer> loadCapacity
) {
}
