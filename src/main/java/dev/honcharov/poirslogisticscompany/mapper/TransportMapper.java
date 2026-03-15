package dev.honcharov.poirslogisticscompany.mapper;

import dev.honcharov.poirslogisticscompany.dto.response.TransportResponse;
import dev.honcharov.poirslogisticscompany.entity.Shipment;
import dev.honcharov.poirslogisticscompany.entity.Transport;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class TransportMapper {

    public TransportResponse toResponse(Transport transport) {
        if (transport == null) return null;

        Long currentWarehouseId = transport.getCurrentWarehouse() != null
                ? transport.getCurrentWarehouse().getId()
                : null;

        List<UUID> transportedShipments = transport.getCurrentlyTransportedShipments()
                .stream()
                .map(Shipment::getShipmentUUID)
                .toList();

        return new TransportResponse(
                transport.getRegistrationNumber(),
                currentWarehouseId,
                transportedShipments,
                transport.getOverallLoadCapacityInKg()
        );
    }
}
