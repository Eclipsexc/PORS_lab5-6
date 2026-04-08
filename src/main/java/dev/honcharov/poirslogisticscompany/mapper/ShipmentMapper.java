package dev.honcharov.poirslogisticscompany.mapper;

import dev.honcharov.poirslogisticscompany.dto.response.ShipmentPositionResponse;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;
import dev.honcharov.poirslogisticscompany.entity.Shipment;
import org.springframework.stereotype.Component;

@Component
public class ShipmentMapper {

    public ShipmentResponse toResponse(Shipment shipment) {
        Long currentWarehouseId = shipment.getCurrentWarehouse() != null
                ? shipment.getCurrentWarehouse().getId()
                : null;

        Long nextWarehouseId = shipment.getNextWarehouse() != null
                ? shipment.getNextWarehouse().getId()
                : null;

        String currentTransportRegistrationNumber = shipment.getCurrentTransport() != null
                ? shipment.getCurrentTransport().getRegistrationNumber()
                : null;

        return new ShipmentResponse(
                shipment.getShipmentUUID(),
                shipment.getReceiver().getId(),
                shipment.getSender().getId(),
                shipment.getShipmentStatus(),
                shipment.getRoute().getId(),
                currentWarehouseId,
                currentTransportRegistrationNumber,
                nextWarehouseId,
                shipment.getType()
        );
    }

    public ShipmentPositionResponse toShipmentPositionResponse(Shipment shipment) {
        return new ShipmentPositionResponse(
                shipment.getCurrentWarehouse() != null ? shipment.getCurrentWarehouse().getId() : null,
                shipment.getCurrentWarehouse() != null ? shipment.getCurrentWarehouse().getCity() : null,
                shipment.getCurrentTransport() != null ? shipment.getCurrentTransport().getRegistrationNumber() : null,
                shipment.getShipmentStatus()
        );
    }
}
