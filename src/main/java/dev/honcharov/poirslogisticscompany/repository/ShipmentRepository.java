package dev.honcharov.poirslogisticscompany.repository;

import dev.honcharov.poirslogisticscompany.model.Shipment;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ShipmentRepository {

    List<Shipment> findAll();

    Optional<Shipment> findByUUID(UUID shipmentUUID);

    List<Shipment> findAllByClientId(Long clientId);

    Shipment save(Shipment shipment);

    void deleteByUUID(UUID shipmentUUID);

    boolean existsByUUID(UUID shipmentUUID);
}
