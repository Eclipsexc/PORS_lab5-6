package dev.honcharov.poirslogisticscompany.repository;

import dev.honcharov.poirslogisticscompany.entity.Shipment;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ShipmentRepository {

    List<Shipment> findAll();

    Optional<Shipment> findByUUID(UUID shipmentUUID);

    List<Shipment> findSentByClientId(Long clientId);

    List<Shipment> findReceivedByClientId(Long clientId);

    Shipment save(Shipment shipment);

    long countByWarehouseIdAndType(Long warehouseId, ShipmentType type);
}
