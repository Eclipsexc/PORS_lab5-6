package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateTransportRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.TransportSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateTransportRequest;
import dev.honcharov.poirslogisticscompany.dto.response.TransportResponse;
import dev.honcharov.poirslogisticscompany.entity.Shipment;
import dev.honcharov.poirslogisticscompany.entity.Transport;
import dev.honcharov.poirslogisticscompany.entity.Warehouse;
import dev.honcharov.poirslogisticscompany.exception.AlreadyExistsException;
import dev.honcharov.poirslogisticscompany.exception.CannotDeleteException;
import dev.honcharov.poirslogisticscompany.exception.CannotUpdateException;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.TransportMapper;
import dev.honcharov.poirslogisticscompany.repository.ShipmentRepository;
import dev.honcharov.poirslogisticscompany.repository.TransportRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.repository.specification.TransportSpecificationBuilder;
import dev.honcharov.poirslogisticscompany.service.ShipmentService;
import dev.honcharov.poirslogisticscompany.service.TransportService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransportServiceImpl implements TransportService {

    private final TransportRepository transportRepository;
    private final TransportMapper transportMapper;
    private final WarehouseRepository warehouseRepository;
    private final ShipmentRepository shipmentRepository;
    private final TransportSpecificationBuilder specificationBuilder;
    private final ShipmentService shipmentService;

    @Override
    public List<TransportResponse> findAll() {
        return transportRepository.findAll().stream()
                .map(transportMapper::toResponse)
                .toList();
    }

    @Override
    public Page<TransportResponse> findAll(TransportSearchRequest searchRequest, Pageable pageable) {
        Specification<Transport> spec = specificationBuilder.build(searchRequest);
        return transportRepository.findAll(spec, pageable)
                .map(transportMapper::toResponse);
    }

    @Override
    public TransportResponse findByRegistrationNumber(String registrationNumber) {
        Transport transport = transportRepository.findById(registrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + registrationNumber));
        return transportMapper.toResponse(transport);
    }

    @Override
    @Transactional
    public TransportResponse create(CreateTransportRequest dto) {
        if (transportRepository.existsById(dto.registrationNumber())) {
            throw new AlreadyExistsException("Transport with registration number " + dto.registrationNumber() + " already exists");
        }

        Warehouse warehouse = warehouseRepository.findById(dto.currentWarehouseId())
                .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + dto.currentWarehouseId()));

        Transport transport = Transport.builder()
                .registrationNumber(dto.registrationNumber())
                .loadCapacity(dto.loadCapacity())
                .currentWarehouse(warehouse)
                .build();

        return transportMapper.toResponse(transportRepository.save(transport));
    }

    @Override
    @Transactional
    public TransportResponse update(String registrationNumber, UpdateTransportRequest dto) {
        Transport transport = transportRepository.findById(registrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + registrationNumber));

        transport.setLoadCapacity(dto.loadCapacity());

        return transportMapper.toResponse(transportRepository.save(transport));
    }

    @Override
    @Transactional
    public TransportResponse updateLocation(String registrationNumber) {
        Transport transport = transportRepository.findById(registrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + registrationNumber));

        if (transport.getCurrentWarehouse() != null) {
            transport.setCurrentWarehouse(null);
        } else {
            List<Shipment> shipments = transport.getCurrentlyTransportedShipments();
            if (shipments == null || shipments.isEmpty()) {
                throw new CannotUpdateException("Transport has no shipments in transit to determine next warehouse");
            }
            transport.setCurrentWarehouse(shipments.getFirst().getNextWarehouse());
            shipments.forEach(shipment -> shipmentService.arriveToNextWarehouse(shipment.getShipmentUUID()));
        }

        return transportMapper.toResponse(transportRepository.save(transport));
    }

    @Override
    @Transactional
    public TransportResponse assignShipment(String registrationNumber, UUID shipmentUUID) {
        Transport transport = transportRepository.findById(registrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + registrationNumber));

        if (transport.getCurrentWarehouse() == null) {
            throw new CannotUpdateException("Transport is on the road");
        }

        Shipment shipment = shipmentRepository.findById(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));

        if (shipment.getCurrentWarehouse() == null || !shipment.getCurrentWarehouse().getId().equals(transport.getCurrentWarehouse().getId())) {
            throw new CannotUpdateException("Shipment is not at the transport's current warehouse");
        }

        List<Shipment> currentlyTransported = transport.getCurrentlyTransportedShipments();
        if (currentlyTransported != null && !currentlyTransported.isEmpty()) {
            Warehouse nextWarehouse = currentlyTransported.getFirst().getNextWarehouse();
            if (shipment.getNextWarehouse() == null || !shipment.getNextWarehouse().getId().equals(nextWarehouse.getId())) {
                throw new CannotUpdateException("Shipments have different next warehouses");
            }
        }

        shipmentService.assignTransport(shipmentUUID, registrationNumber);

        if (currentlyTransported != null) {
            currentlyTransported.add(shipment);
        }

        return transportMapper.toResponse(transportRepository.save(transport));
    }

    @Override
    @Transactional
    public void delete(String registrationNumber) {
        Transport transport = transportRepository.findById(registrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + registrationNumber));

        if (!transport.getCurrentlyTransportedShipments().isEmpty()) {
            throw new CannotDeleteException("Cannot delete transport with shipments in transit");
        }

        transportRepository.delete(transport);
    }
}
