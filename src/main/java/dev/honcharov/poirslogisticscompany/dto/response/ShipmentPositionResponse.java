package dev.honcharov.poirslogisticscompany.dto.response;

import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;

public record ShipmentPositionResponse(
        Long currentWarehouseId,
        OperatedCities currentCity,
        String currentTransportRegistrationNumber,
        ShipmentStatus status
) {
}
