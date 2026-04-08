package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateShipmentRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateShipmentStatus;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentPositionResponse;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;
import dev.honcharov.poirslogisticscompany.entity.*;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;
import dev.honcharov.poirslogisticscompany.exception.CannotDeleteException;
import dev.honcharov.poirslogisticscompany.exception.CannotUpdateException;
import dev.honcharov.poirslogisticscompany.exception.InsufficientCapacityException;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.ShipmentMapper;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import dev.honcharov.poirslogisticscompany.repository.RouteRepository;
import dev.honcharov.poirslogisticscompany.repository.ShipmentRepository;
import dev.honcharov.poirslogisticscompany.repository.TransportRepository;
import dev.honcharov.poirslogisticscompany.repository.specification.ShipmentSpecificationBuilder;
import dev.honcharov.poirslogisticscompany.service.ShipmentService;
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
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final ClientRepository clientRepository;
    private final RouteRepository routeRepository;
    private final TransportRepository transportRepository;
    private final ShipmentMapper shipmentMapper;
    private final ShipmentSpecificationBuilder specificationBuilder;

    @Override
    public List<ShipmentResponse> getAll() {
        return shipmentRepository.findAll().stream()
                .map(shipmentMapper::toResponse)
                .toList();
    }

    @Override
    public Page<ShipmentResponse> findAll(ShipmentSearchRequest searchRequest, Pageable pageable) {
        Specification<Shipment> spec = specificationBuilder.build(searchRequest);
        return shipmentRepository.findAll(spec, pageable)
                .map(shipmentMapper::toResponse);
    }

    @Override
    public ShipmentResponse findByUUID(UUID shipmentUUID) {
        Shipment shipment = shipmentRepository.findById(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));
        return shipmentMapper.toResponse(shipment);
    }

    @Override
    public ShipmentPositionResponse getCurrentPosition(UUID shipmentUUID) {
        Shipment shipment = shipmentRepository.findById(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));

        return shipmentMapper.toShipmentPositionResponse(shipment);
    }

    @Override
    @Transactional
    public ShipmentResponse create(CreateShipmentRequest dto) {
        Client receiver = clientRepository.findById(dto.receiverId())
                .orElseThrow(() -> new NotFoundException("Receiver not found with id: " + dto.receiverId()));

        Client sender = clientRepository.findById(dto.senderId())
                .orElseThrow(() -> new NotFoundException("Sender not found with id: " + dto.senderId()));

        Route route = routeRepository.findById(dto.routeId())
                .orElseThrow(() -> new NotFoundException("Route not found with id: " + dto.routeId()));

        Warehouse initialWarehouse = route.getStops().stream()
                .filter(rs -> rs.getStopOrder() == 1)
                .map(RouteStop::getWarehouse)
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Initial warehouse not found in route"));

        if (!initialWarehouse.getCapacity().containsKey(dto.type())) {
            throw new InsufficientCapacityException(
                    "Initial warehouse (id: " + initialWarehouse.getId() + ") cannot accept shipments of type: " + dto.type());
        }

        long currentCount = shipmentRepository.countByCurrentWarehouseIdAndType(initialWarehouse.getId(), dto.type());
        Integer maxCapacity = initialWarehouse.getCapacity().get(dto.type());

        if (currentCount >= maxCapacity) {
            throw new InsufficientCapacityException(
                    "Initial warehouse (id: " + initialWarehouse.getId() + ") is full for shipment type: " + dto.type() +
                            ". Current: " + currentCount + ", Max: " + maxCapacity);
        }

        List<Warehouse> otherWarehouses = route.getStops().stream()
                .filter(rs -> rs.getStopOrder() > 1)
                .map(RouteStop::getWarehouse)
                .toList();

        for (Warehouse warehouse : otherWarehouses) {
            if (!warehouse.getCapacity().containsKey(dto.type())) {
                throw new InsufficientCapacityException(
                        "Warehouse (id: " + warehouse.getId() + ") in route cannot accept shipments of type: " + dto.type()
                );
            }
        }

        Warehouse nextWarehouse = route.getStops().stream()
                .filter(rs -> rs.getStopOrder() == 2)
                .map(RouteStop::getWarehouse)
                .findFirst()
                .orElse(null);

        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .receiver(receiver)
                .sender(sender)
                .shipmentStatus(ShipmentStatus.PENDING)
                .route(route)
                .currentWarehouse(initialWarehouse)
                .nextWarehouse(nextWarehouse)
                .type(dto.type())
                .build();

        return shipmentMapper.toResponse(shipmentRepository.save(shipment));
    }

    @Transactional
    @Override
    public void updateStatus(
            UUID shipmentUUID,
            UpdateShipmentStatus dto
    ) {
        Shipment shipment = shipmentRepository.findById(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));

        if (shipment.getShipmentStatus() == ShipmentStatus.CLOSED) {
            throw new CannotUpdateException("Shipment is CLOSED. Cannot update status.");
        }

        if (shipment.getCurrentTransport() != null) {
            throw new CannotUpdateException("Shipment is on the road. Cannot update status");
        }

        if (dto.status() == ShipmentStatus.CLOSED) {
            shipment.getReceiver().getReceivedShipments().add(shipment);
        }

        shipment.setShipmentStatus(dto.status());
        shipmentRepository.save(shipment);
    }

    @Transactional
    @Override
    public void assignTransport(UUID shipmentUUID, String transportRegistrationNumber) {
        Shipment shipment = shipmentRepository.findById(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));

        if (shipment.getShipmentStatus() == ShipmentStatus.CLOSED
                || shipment.getShipmentStatus() == ShipmentStatus.DELIVERED) {
            throw new CannotUpdateException("Shipment is DELIVERED or CLOSED. Cannot assign transport.");
        }

        Transport transport = transportRepository.findById(transportRegistrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + transportRegistrationNumber));

        shipment.setCurrentTransport(transport);
        shipment.setCurrentWarehouse(null);
        shipmentRepository.save(shipment);
    }

    @Transactional
    @Override
    public void arriveToNextWarehouse(UUID shipmentUUID) {
        Shipment shipment = shipmentRepository.findById(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));

        if (shipment.getShipmentStatus() == ShipmentStatus.CLOSED
                || shipment.getShipmentStatus() == ShipmentStatus.DELIVERED) {
            throw new CannotUpdateException("Shipment is DELIVERED or CLOSED. Cannot update location.");
        }

        Warehouse arrivedWarehouse = shipment.getNextWarehouse();
        if (arrivedWarehouse == null) {
            throw new CannotUpdateException("Shipment has already arrived at its final destination.");
        }

        int currentStopOrder = shipment.getRoute().getStops().stream()
                .filter(rs -> rs.getWarehouse().getId().equals(arrivedWarehouse.getId()))
                .map(RouteStop::getStopOrder)
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Current destination warehouse not found in the route."));

        Warehouse newNextWarehouse = shipment.getRoute().getStops().stream()
                .filter(rs -> rs.getStopOrder() == currentStopOrder + 1)
                .map(RouteStop::getWarehouse)
                .findFirst()
                .orElse(null);

        shipment.setCurrentWarehouse(arrivedWarehouse);
        shipment.setNextWarehouse(newNextWarehouse);
        shipment.setCurrentTransport(null);
        shipmentRepository.save(shipment);
    }

    @Override
    @Transactional
    public void delete(UUID shipmentUUID) {
        Shipment shipment = shipmentRepository.findById(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));

        if (shipment.getShipmentStatus() != ShipmentStatus.PENDING &&
            shipment.getShipmentStatus() != ShipmentStatus.CLOSED) {
            throw new CannotDeleteException("Shipments with status PENDING or CLOSED cannot be deleted");
        }

        shipmentRepository.delete(shipment);
    }
}
