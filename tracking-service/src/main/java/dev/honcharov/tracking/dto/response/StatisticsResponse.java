package dev.honcharov.tracking.dto.response;

import dev.honcharov.tracking.entity.enums.OperatedCities;
import dev.honcharov.tracking.entity.enums.ShipmentType;

import java.util.List;
import java.util.Map;

public record StatisticsResponse(
        long sentLastDay,
        long sentLast3Days,
        long sentLastWeek,
        long sentLastMonth,
        List<TransportStats> transports,
        List<WarehouseStats> warehouses,
        List<Long> top3Routes
) {
    public record TransportStats(String registrationNumber, Map<ShipmentType, Long> shipmentsByType) {
    }

    public record WarehouseStats(Long id, OperatedCities city, Map<ShipmentType, Long> shipmentsByType) {
    }
}
