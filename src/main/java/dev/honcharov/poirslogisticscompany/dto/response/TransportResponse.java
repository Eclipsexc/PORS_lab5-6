package dev.honcharov.poirslogisticscompany.dto.response;

import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;

import java.util.Map;

public record TransportResponse(
        String registrationNumber,
        Long currentWarehouseId,
        Map<ShipmentType, Integer> loadCapacity
) {
}
