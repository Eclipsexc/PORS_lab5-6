package dev.honcharov.poirslogisticscompany.dto.response;

import java.util.UUID;

public record TransportResponse(
        String registrationNumber,
        Long currentWarehouseId,
        UUID currentShipment
) {
}
