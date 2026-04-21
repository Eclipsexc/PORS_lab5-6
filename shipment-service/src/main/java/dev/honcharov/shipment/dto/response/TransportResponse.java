package dev.honcharov.shipment.dto.response;

import dev.honcharov.shipment.entity.enums.ShipmentType;

import java.util.Map;

public record TransportResponse(
        String registrationNumber,
        Long currentWarehouseId,
        Map<ShipmentType, Integer> loadCapacity
) {}
