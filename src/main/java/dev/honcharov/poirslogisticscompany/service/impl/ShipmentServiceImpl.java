package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.CreateShipmentRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;
import dev.honcharov.poirslogisticscompany.entity.*;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;
import dev.honcharov.poirslogisticscompany.exception.InsufficientCapacityException;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.ShipmentMapper;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import dev.honcharov.poirslogisticscompany.repository.RouteRepository;
import dev.honcharov.poirslogisticscompany.repository.ShipmentRepository;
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
    private final RouteRepository routeRepository;
    private final ShipmentMapper shipmentMapper;

    @Override
    public List<ShipmentResponse> getAll() {
        return shipmentRepository.findAll().stream()
                .map(shipmentMapper::toResponse)
                .toList();
    }

    @Override
    public ShipmentResponse findByUUID(
            UUID shipmentUUID
    ) {
        Shipment shipment = shipmentRepository.findByUUID(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));
        return shipmentMapper.toResponse(shipment);
    }

    @Override
    public List<ShipmentResponse> findSentByClientId(
            Long clientId
    ) {
        return shipmentRepository.findSentByClientId(clientId).stream()
                .map(shipmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<ShipmentResponse> findReceivedByClientId(
            Long clientId
    ) {
        return shipmentRepository.findReceivedByClientId(clientId).stream()
                .map(shipmentMapper::toResponse)
                .toList();
    }

    @Override
    public ShipmentResponse create(
            CreateShipmentRequest dto
    ) {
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
                .get();

        if (!initialWarehouse.getCapacity().containsKey(dto.type())) {
            throw new InsufficientCapacityException(
                    "Initial warehouse (id: " + initialWarehouse.getId() + ") cannot accept shipments of type: " + dto.type());
        }

        long currentCount = shipmentRepository.countByWarehouseIdAndType(initialWarehouse.getId(), dto.type());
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
                .get();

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

        sender.getSentShipments().add(shipment);
        return shipmentMapper.toResponse(shipmentRepository.save(shipment));
    }
}
