package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.ShipmentDto;
import dev.honcharov.poirslogisticscompany.model.Shipment;

import java.util.List;
import java.util.UUID;

public interface ShipmentService {

    List<Shipment> findAll();

    Shipment findByUUID(UUID shipmentUUID);

    List<Shipment> findAllByClientId(Long clientId);

    Shipment create(ShipmentDto dto);

    Shipment update(
            UUID shipmentUUID,
            ShipmentDto dto
    );

    void delete(UUID shipmentUUID);
}
