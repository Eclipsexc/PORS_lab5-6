package dev.honcharov.shipment.mapper;

import dev.honcharov.shipment.dto.response.ShipmentPositionResponse;
import dev.honcharov.shipment.dto.response.ShipmentResponse;
import dev.honcharov.shipment.entity.Shipment;
import org.springframework.stereotype.Component;

@Component
public class ShipmentMapper {

    public ShipmentResponse toResponse(Shipment shipment) {
        return new ShipmentResponse(
                shipment.getShipmentUUID(),
                shipment.getReceiverId(),
                shipment.getSenderId(),
                shipment.getShipmentStatus(),
                shipment.getRouteId(),
                shipment.getCurrentWarehouseId(),
                shipment.getCurrentTransportId(),
                shipment.getNextWarehouseId(),
                shipment.getType()
        );
    }

    public ShipmentPositionResponse toShipmentPositionResponse(Shipment shipment) {
        return new ShipmentPositionResponse(
                shipment.getCurrentWarehouseId(),
                shipment.getCurrentTransportId(),
                shipment.getShipmentStatus()
        );
    }
}
