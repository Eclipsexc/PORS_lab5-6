package dev.honcharov.poirslogisticscompany.dto.response;

import java.util.List;
import java.util.UUID;

public record TransportResponse(
        String registrationNumber,
        Long currentWarehouseId,
        List<UUID> currentlyTransportedShipmentsUUID,
        double overallLoadCapacityInKg
) {
}
