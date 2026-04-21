package dev.honcharov.shipment.dto.request.search;

import dev.honcharov.shipment.entity.enums.ShipmentStatus;
import dev.honcharov.shipment.entity.enums.ShipmentType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShipmentSearchRequest {
    private Long senderId;
    private Long receiverId;
    private ShipmentStatus shipmentStatus;
    private Long routeId;
    private Long currentWarehouseId;
    private String currentTransportId;
    private ShipmentType type;
}
