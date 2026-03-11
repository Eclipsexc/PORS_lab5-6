package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.CreateRouteStopRequest;
import dev.honcharov.poirslogisticscompany.dto.request.CreateShipmentRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.ShipmentMapper;
import dev.honcharov.poirslogisticscompany.model.*;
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
    public List<ShipmentResponse> findAll() {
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
    public List<ShipmentResponse> findAllByClientId(
            Long clientId
    ) {
        return shipmentRepository.findAllByClientId(clientId).stream()
                .map(shipmentMapper::toResponse)
                .toList();
    }

    @Override
    public ShipmentResponse create(
            CreateShipmentRequest dto
    ) {
        Client client = clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + dto.clientId()));

        Shipment shipment = Shipment.builder()
                .shipmentUUID(UUID.randomUUID())
                .client(client)
                .status(Status.PENDING)
                .build();

        client.getShipments().add(shipment);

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
