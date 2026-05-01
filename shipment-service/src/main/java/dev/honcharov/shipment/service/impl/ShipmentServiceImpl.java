package dev.honcharov.shipment.service.impl;

import dev.honcharov.shipment.client.RoutingServiceClient;
import dev.honcharov.shipment.client.TrackingServiceClient;
import dev.honcharov.shipment.client.WarehouseServiceClient;
import dev.honcharov.shipment.dto.request.create.CreateShipmentRequest;
import dev.honcharov.shipment.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.shipment.dto.request.update.UpdateShipmentStatus;
import dev.honcharov.shipment.dto.response.*;
import dev.honcharov.shipment.entity.Shipment;
import dev.honcharov.shipment.entity.enums.ShipmentStatus;
import dev.honcharov.shipment.exception.CannotDeleteException;
import dev.honcharov.shipment.exception.CannotUpdateException;
import dev.honcharov.shipment.exception.InsufficientCapacityException;
import dev.honcharov.shipment.exception.NotFoundException;
import dev.honcharov.shipment.mapper.ShipmentMapper;
import dev.honcharov.shipment.repository.ShipmentRepository;
import dev.honcharov.shipment.repository.specification.ShipmentSpecificationBuilder;
import dev.honcharov.shipment.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final ShipmentMapper shipmentMapper;
    private final ShipmentSpecificationBuilder specificationBuilder;
    private final TrackingServiceClient trackingServiceClient;
    private final RoutingServiceClient routingServiceClient;
    private final WarehouseServiceClient warehouseServiceClient;

    @Override
    public List<ShipmentResponse> getAll() {
        return shipmentRepository.findAll().stream().map(shipmentMapper::toResponse).toList();
    }

    @Override
    public Page<ShipmentResponse> findAll(
            ShipmentSearchRequest searchRequest,
            Pageable pageable
    ) {
        Specification<Shipment> spec = specificationBuilder.build(searchRequest);
        return shipmentRepository.findAll(spec, pageable).map(shipmentMapper::toResponse);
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
        trackingServiceClient.findById(dto.receiverId());
        trackingServiceClient.findById(dto.senderId());
        RouteResponse route = routingServiceClient.findById(dto.routeId());

        WarehouseResponse initialWarehouse = route.routeStops().stream()
                .filter(rs -> rs.stopOrder() == 1)
                .map(RouteStopResponse::warehouseId)
                .map(warehouseServiceClient::findById)
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Initial warehouse not found in route"));

        if (!initialWarehouse.capacity().containsKey(dto.type())) {
            throw new InsufficientCapacityException(
                    "Initial warehouse (id: " + initialWarehouse.id() + ") cannot accept shipments of type: " + dto.type());
        }

        long currentCount = shipmentRepository.countByCurrentWarehouseIdAndType(initialWarehouse.id(), dto.type());
        Integer maxCapacity = initialWarehouse.capacity().get(dto.type());

        if (currentCount >= maxCapacity) {
            throw new InsufficientCapacityException(
                    "Initial warehouse (id: " + initialWarehouse.id() + ") is full for shipment type: " + dto.type() +
                            ". Current: " + currentCount + ", Max: " + maxCapacity);
        }

        List<WarehouseResponse> otherWarehouses = route.routeStops().stream()
                .filter(rs -> rs.stopOrder() > 1)
                .map(RouteStopResponse::warehouseId)
                .map(warehouseServiceClient::findById)
                .toList();

        for (WarehouseResponse warehouse : otherWarehouses) {
            if (!warehouse.capacity().containsKey(dto.type())) {
                throw new InsufficientCapacityException(
                        "Warehouse (id: " + warehouse.id() + ") in route cannot accept shipments of type: " + dto.type()
                );
            }
        }

        Long nextWarehouseId = route.routeStops().stream()
                .filter(rs -> rs.stopOrder() == 2)
                .map(RouteStopResponse::warehouseId)
                .findFirst()
                .orElse(null);

        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .senderId(dto.senderId())
                .receiverId(dto.receiverId())
                .routeId(dto.routeId())
                .shipmentStatus(ShipmentStatus.PENDING)
                .type(dto.type())
                .currentWarehouseId(initialWarehouse.id())
                .nextWarehouseId(nextWarehouseId)
                .sentAt(LocalDateTime.now())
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
        if (shipment.getCurrentTransportId() != null) {
            throw new CannotUpdateException("Shipment is on the road. Cannot update status");
        }

        shipment.setShipmentStatus(dto.status());
        shipmentRepository.save(shipment);
    }

    @Transactional
    @Override
    public void assignTransport(
            UUID shipmentUUID,
            String transportRegistrationNumber
    ) {
        Shipment shipment = shipmentRepository.findById(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));

        if (shipment.getShipmentStatus() == ShipmentStatus.CLOSED
                || shipment.getShipmentStatus() == ShipmentStatus.DELIVERED) {
            throw new CannotUpdateException("Shipment is DELIVERED or CLOSED. Cannot assign transport.");
        }

        shipment.setCurrentTransportId(transportRegistrationNumber);
        shipment.setCurrentWarehouseId(null);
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

        Long arrivedWarehouseId = shipment.getNextWarehouseId();
        if (arrivedWarehouseId == null) {
            throw new CannotUpdateException("Shipment has already arrived at its final destination.");
        }

        RouteResponse routeResponse = routingServiceClient.findById(shipment.getRouteId());
        int currentStopOrder = routeResponse.routeStops().stream()
                .filter(rs -> rs.warehouseId().equals(arrivedWarehouseId))
                .map(RouteStopResponse::stopOrder)
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Current destination warehouse not found in the route."));

        Long newNextWarehouseId = routeResponse.routeStops().stream()
                .filter(rs -> rs.stopOrder() == currentStopOrder + 1)
                .map(RouteStopResponse::warehouseId)
                .findFirst()
                .orElse(null);

        shipment.setCurrentWarehouseId(arrivedWarehouseId);
        shipment.setNextWarehouseId(newNextWarehouseId);
        shipment.setCurrentTransportId(null);
        shipmentRepository.save(shipment);
    }

    @Override
    @Transactional
    public void delete(UUID shipmentUUID) {
        Shipment shipment = shipmentRepository.findById(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));

        if (shipment.getShipmentStatus() != ShipmentStatus.PENDING &&
                shipment.getShipmentStatus() != ShipmentStatus.CLOSED) {
            throw new CannotDeleteException("Only shipments with status PENDING or CLOSED can be deleted");
        }

        shipmentRepository.delete(shipment);
    }
}
