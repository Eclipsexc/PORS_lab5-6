package dev.honcharov.poirslogisticscompany.dto.request.search;

import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;

public record ShipmentSearchRequest(
    Long senderId,
    Long receiverId,
    ShipmentStatus shipmentStatus,
    Long routeId,
    Long currentWarehouseId,
    String currentTransportId,
    ShipmentType type
) {}
