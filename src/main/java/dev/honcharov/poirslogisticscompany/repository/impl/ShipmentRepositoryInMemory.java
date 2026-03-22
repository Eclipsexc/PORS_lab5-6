package dev.honcharov.poirslogisticscompany.repository.impl;

import dev.honcharov.poirslogisticscompany.entity.Shipment;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import dev.honcharov.poirslogisticscompany.repository.ShipmentRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class ShipmentRepositoryInMemory implements ShipmentRepository {

    private List<Shipment> database;

    public ShipmentRepositoryInMemory() {
        database = new CopyOnWriteArrayList<>();
    }

    @Override
    public List<Shipment> findAll() {
        return database;
    }

    @Override
    public Optional<Shipment> findByUUID(UUID shipmentUUID) {
        return database.stream()
                .filter(s -> s.getShipmentUUID().equals(shipmentUUID))
                .findFirst();
    }

    @Override
    public List<Shipment> findSentByClientId(Long clientId) {
        return database.stream()
                .filter(s -> s.getSender().getId().equals(clientId))
                .toList();
    }

    @Override
    public List<Shipment> findReceivedByClientId(Long clientId) {
        return database.stream()
                .filter(s -> s.getReceiver().getId().equals(clientId) && s.getShipmentStatus() == ShipmentStatus.CLOSED)
                .toList();
    }

    @Override
    public Shipment save(Shipment shipment) {
        database.add(shipment);
        return shipment;
    }

    @Override
    public long countByWarehouseIdAndType(Long warehouseId, ShipmentType type) {
        return database.stream()
                .filter(s -> s.getCurrentWarehouse() != null)
                .filter(s -> s.getCurrentWarehouse().getId().equals(warehouseId))
                .filter(s -> s.getType() == type)
                .filter(s -> s.getShipmentStatus() != ShipmentStatus.CLOSED)
                .count();
    }
}
