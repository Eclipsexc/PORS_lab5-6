package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.CreateRouteStopRequest;
import dev.honcharov.poirslogisticscompany.dto.request.CreateShipmentRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.ShipmentMapper;
import dev.honcharov.poirslogisticscompany.entity.*;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import dev.honcharov.poirslogisticscompany.repository.ShipmentRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final ClientRepository clientRepository;
    private final WarehouseRepository warehouseRepository;
    private final ShipmentMapper shipmentMapper;

    @Override
    public List<ShipmentResponse> getAll() {
        return shipmentRepository.findAll().stream()
                .map(shipmentMapper::toResponse)
                .toList();
    }

    @Override
    public ShipmentResponse getByUUID(
            UUID shipmentUUID
    ) {
        Shipment shipment = shipmentRepository.findByUUID(shipmentUUID)
                .orElseThrow(() -> new NotFoundException("Shipment not found with UUID: " + shipmentUUID));
        return shipmentMapper.toResponse(shipment);
    }

    @Override
    public List<ShipmentResponse> getSentByClientId(
            Long clientId
    ) {
        return shipmentRepository.getSentByClientId(clientId).stream()
                .map(shipmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<ShipmentResponse> getReceivedByClientId(
            Long clientId
    ) {
        return shipmentRepository.getReceivedByClientId(clientId).stream()
                .map(shipmentMapper::toResponse)
                .toList();
    }

    @Override
    public ShipmentResponse create(
            CreateShipmentRequest dto
    ) {
        Client receiver = clientRepository.findById(dto.receiverClientId())
                .orElseThrow(() -> new NotFoundException("Receiver not found with id: " + dto.receiverClientId()));

        Client sender = clientRepository.findById(dto.senderClientId())
                .orElseThrow(() -> new NotFoundException("Sender not found with id: " + dto.senderClientId()));

        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .receiver(receiver)
                .sender(sender)
                .status(Status.PENDING)
                .build();

        sender.getSentShipments().add(shipment);

        List<RouteStop> routeStops = new ArrayList<>();
        for (CreateRouteStopRequest rs : dto.routeStops()) {
            Warehouse warehouse = warehouseRepository.findById(rs.warehouseId())
                    .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + rs.warehouseId()));

            routeStops.add(new RouteStop(rs.stopOrder(), warehouse));
        }

        Route route = Route.builder()
                .shipment(shipment)
                .stops(routeStops)
                .build();
        shipment.setRoute(route);

        return shipmentMapper.toResponse(shipmentRepository.save(shipment));
    }
}
