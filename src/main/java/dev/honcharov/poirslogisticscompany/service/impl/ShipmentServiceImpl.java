package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.AddressDto;
import dev.honcharov.poirslogisticscompany.dto.ShipmentDto;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.model.Address;
import dev.honcharov.poirslogisticscompany.model.Client;
import dev.honcharov.poirslogisticscompany.model.Shipment;
import dev.honcharov.poirslogisticscompany.model.Warehouse;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import dev.honcharov.poirslogisticscompany.repository.ShipmentRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final ClientRepository clientRepository;
    private final WarehouseRepository warehouseRepository;

    @Override
    public List<Shipment> findAll() {
        return shipmentRepository.findAll();
    }

    @Override
    public Shipment findByUUID(
            UUID shipmentUUID
    ) {
        return shipmentRepository.findByUUID(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));
    }

    @Override
    public List<Shipment> findAllByClientId(
            Long clientId
    ) {
        return shipmentRepository.findAllByClientId(clientId);
    }

    @Override
    public Shipment create(
            ShipmentDto dto
    ) {
        Client client = clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + dto.clientId()));

        Warehouse currentWarehouse = null;
        if (dto.currentWarehouseId() != null) {
            currentWarehouse = warehouseRepository.findById(dto.currentWarehouseId())
                    .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + dto.currentWarehouseId()));
        }

        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .client(client)
                .status(dto.status())
                .currentWarehouse(currentWarehouse)
                .deliveryAddress(mapAddress(dto.deliveryAddress()))
                .build();

        return shipmentRepository.save(shipment);
    }

    @Override
    public Shipment update(
            UUID shipmentUUID,
            ShipmentDto dto
    ) {
        Shipment existing = findByUUID(shipmentUUID);

        Client client = clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + dto.clientId()));

        Warehouse currentWarehouse = null;
        if (dto.currentWarehouseId() != null) {
            currentWarehouse = warehouseRepository.findById(dto.currentWarehouseId())
                    .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + dto.currentWarehouseId()));
        }

        existing.setClient(client);
        existing.setStatus(dto.status());
        existing.setCurrentWarehouse(currentWarehouse);
        existing.setDeliveryAddress(mapAddress(dto.deliveryAddress()));

        return shipmentRepository.save(existing);
    }

    @Override
    public void delete(
            UUID shipmentUUID
    ) {
        if (!shipmentRepository.existsByUUID(shipmentUUID)) {
            throw new NotFoundException("Shipment not found with UUID: " + shipmentUUID);
        }
        shipmentRepository.deleteByUUID(shipmentUUID);
    }

    private Address mapAddress(AddressDto dto) {
        if (dto == null) {
            return null;
        }
        return Address.builder()
                .country(dto.country())
                .region(dto.region())
                .city(dto.city())
                .street(dto.street())
                .houseNumber(dto.houseNumber())
                .build();
    }
}
