package dev.honcharov.poirslogisticscompany.dto.request.update;

import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;

public record UpdateShipmentStatus(
        ShipmentStatus status
) {
}
