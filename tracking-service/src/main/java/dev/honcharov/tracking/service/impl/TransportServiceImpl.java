package dev.honcharov.tracking.service.impl;

import dev.honcharov.tracking.client.ShipmentServiceClient;
import dev.honcharov.tracking.client.WarehouseServiceClient;
import dev.honcharov.tracking.dto.request.create.CreateTransportRequest;
import dev.honcharov.tracking.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.tracking.dto.request.search.TransportSearchRequest;
import dev.honcharov.tracking.dto.request.update.UpdateTransportRequest;
import dev.honcharov.tracking.dto.response.ShipmentResponse;
import dev.honcharov.tracking.dto.response.TransportResponse;
import dev.honcharov.tracking.entity.Transport;
import dev.honcharov.tracking.exception.AlreadyExistsException;
import dev.honcharov.tracking.exception.CannotDeleteException;
import dev.honcharov.tracking.exception.CannotUpdateException;
import dev.honcharov.tracking.exception.NotFoundException;
import dev.honcharov.tracking.mapper.TransportMapper;
import dev.honcharov.tracking.repository.TransportRepository;
import dev.honcharov.tracking.repository.specification.TransportSpecificationBuilder;
import dev.honcharov.tracking.service.TransportService;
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
    private final TransportSpecificationBuilder specificationBuilder;
    private final ShipmentServiceClient shipmentServiceClient;
    private final WarehouseServiceClient warehouseServiceClient;

    @Override
    public List<TransportResponse> findAll() {
        return transportRepository.findAll().stream()
                .map(transportMapper::toResponse)
                .toList();
    }

    @Override
    public Page<TransportResponse> findAll(
            TransportSearchRequest searchRequest,
            Pageable pageable
    ) {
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

        warehouseServiceClient.findById(dto.currentWarehouseId());

        Transport transport = Transport.builder()
                .registrationNumber(dto.registrationNumber())
                .loadCapacity(dto.loadCapacity())
                .currentWarehouseId(dto.currentWarehouseId())
                .build();

        return transportMapper.toResponse(transportRepository.save(transport));
    }

    @Override
    @Transactional
    public TransportResponse update(
            String registrationNumber,
            UpdateTransportRequest dto
    ) {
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

        if (transport.getCurrentWarehouseId() != null) {
            transport.setCurrentWarehouseId(null);
        } else {
            var searchRequest = new ShipmentSearchRequest(null, null, registrationNumber);
            Page<ShipmentResponse> shipments = shipmentServiceClient.findAll(searchRequest);
            if (shipments.toList().isEmpty()) {
                throw new CannotUpdateException("Transport has no shipments in transit to determine next warehouse");
            }
            Long nextWarehouseId = shipments.toList().getFirst().nextWarehouseId();
            transport.setCurrentWarehouseId(nextWarehouseId);
            shipments.forEach(s -> shipmentServiceClient.arriveToNextWarehouse(s.shipmentUUID()));
            throw new CannotUpdateException("Transport location update requires OpenFeign integration with shipment-service");
        }

        return transportMapper.toResponse(transportRepository.save(transport));
    }

    @Override
    @Transactional
    public TransportResponse assignShipment(
            String registrationNumber,
            UUID shipmentUUID
    ) {
        Transport transport = transportRepository.findById(registrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + registrationNumber));

        if (transport.getCurrentWarehouseId() == null) {
            throw new CannotUpdateException("Transport is on the road");
        }

        ShipmentResponse shipment = shipmentServiceClient.findByUUID(shipmentUUID);

        if (shipment.currentWarehouseId() == null || !shipment.currentWarehouseId().equals(transport.getCurrentWarehouseId())) {
            throw new CannotUpdateException("Shipment is not at the transport's current warehouse");
        }

        var searchRequest = new ShipmentSearchRequest(null, null, registrationNumber);
        Page<ShipmentResponse> currentlyTransported = shipmentServiceClient.findAll(searchRequest);
        if (currentlyTransported != null && !currentlyTransported.isEmpty()) {
            Long nextWarehouseId = currentlyTransported.toList().getFirst().nextWarehouseId();
            if (shipment.nextWarehouseId() == null || !shipment.nextWarehouseId().equals(nextWarehouseId)) {
                throw new CannotUpdateException("Shipments have different next warehouses");
            }
        }

        shipmentServiceClient.assignTransport(shipmentUUID, registrationNumber);

        return transportMapper.toResponse(transportRepository.save(transport));
    }

    @Override
    @Transactional
    public void delete(String registrationNumber) {
        Transport transport = transportRepository.findById(registrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + registrationNumber));

        var searchRequest = new ShipmentSearchRequest(null, null, registrationNumber);
        Page<ShipmentResponse> shipments = shipmentServiceClient.findAll(searchRequest);
        if (!shipments.toList().isEmpty()) {
            throw new CannotDeleteException("Cannot delete transport with shipments in transit");
        }

        transportRepository.delete(transport);
    }
}
