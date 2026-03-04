package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.RouteDto;
import dev.honcharov.poirslogisticscompany.model.Route;
import dev.honcharov.poirslogisticscompany.model.Shipment;
import dev.honcharov.poirslogisticscompany.model.Warehouse;
import dev.honcharov.poirslogisticscompany.repository.RouteRepository;
import dev.honcharov.poirslogisticscompany.repository.ShipmentRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;
    private final ShipmentRepository shipmentRepository;
    private final WarehouseRepository warehouseRepository;

    @Override
    public List<Route> findAll() {
        return routeRepository.findAll();
    }

    @Override
    public Route findByShipmentUUID(
            UUID shipmentUUID
    ) {
        return routeRepository.findByShipmentUUID(shipmentUUID)
                .orElseThrow(() -> new RuntimeException("Route not found for shipment UUID: " + shipmentUUID));
    }

    @Override
    public Route create(
            RouteDto dto
    ) {
        Shipment shipment = shipmentRepository.findById(dto.shipmentId())
                .orElseThrow(() -> new RuntimeException("Shipment not found with id: " + dto.shipmentId()));

        List<Warehouse> warehouses = resolveWarehouses(dto.warehouseIds());

        Route route = Route.builder()
                .shipment(shipment)
                .warehouses(warehouses)
                .build();

        return routeRepository.save(route);
    }

    @Override
    public Route update(
            UUID shipmentUUID,
            RouteDto dto
    ) {
        Route existing = findByShipmentUUID(shipmentUUID);

        Shipment shipment = shipmentRepository.findById(dto.shipmentId())
                .orElseThrow(() -> new RuntimeException("Shipment not found with id: " + dto.shipmentId()));

        List<Warehouse> warehouses = resolveWarehouses(dto.warehouseIds());

        existing.setShipment(shipment);
        existing.setWarehouses(warehouses);

        return routeRepository.save(existing);
    }

    @Override
    public void delete(
            Long shipmentId
    ) {
        if (!routeRepository.existsByShipmentId(shipmentId)) {
            throw new RuntimeException("Route not found for shipment id: " + shipmentId);
        }
        routeRepository.deleteByShipmentId(shipmentId);
    }

    private List<Warehouse> resolveWarehouses(List<Long> warehouseIds) {
        if (warehouseIds == null || warehouseIds.isEmpty()) {
            return List.of();
        }
        return warehouseIds.stream()
                .map(wid -> warehouseRepository.findById(wid)
                        .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + wid)))
                .collect(Collectors.toList());
    }
}
