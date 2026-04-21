package dev.honcharov.tracking.service.impl;

import dev.honcharov.tracking.client.ShipmentServiceClient;
import dev.honcharov.tracking.client.WarehouseServiceClient;
import dev.honcharov.tracking.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.tracking.dto.response.ShipmentResponse;
import dev.honcharov.tracking.dto.response.StatisticsResponse;
import dev.honcharov.tracking.dto.response.WarehouseResponse;
import dev.honcharov.tracking.entity.enums.ShipmentType;
import dev.honcharov.tracking.repository.TransportRepository;
import dev.honcharov.tracking.service.StatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatisticsServiceImpl implements StatisticsService {

    private final TransportRepository transportRepository;
    private final ShipmentServiceClient shipmentServiceClient;
    private final WarehouseServiceClient warehouseServiceClient;

    @Override
    public StatisticsResponse getStatistics() {
        List<ShipmentResponse> allShipments = shipmentServiceClient
                .findAll(new ShipmentSearchRequest(null, null, null))
                .getContent();

        List<StatisticsResponse.TransportStats> transportStats = transportRepository.findAll().stream()
                .map(t -> {
                    Map<ShipmentType, Long> shipmentsByType = shipmentServiceClient
                            .findAll(new ShipmentSearchRequest(null, null, t.getRegistrationNumber()))
                            .getContent().stream()
                            .collect(Collectors.groupingBy(ShipmentResponse::type, Collectors.counting()));
                    return new StatisticsResponse.TransportStats(t.getRegistrationNumber(), shipmentsByType);
                })
                .toList();

        List<WarehouseResponse> allWarehouses = warehouseServiceClient.findAll();
        List<StatisticsResponse.WarehouseStats> warehouseStats = allWarehouses.stream()
                .map(w -> {
                    Map<ShipmentType, Long> shipmentsByType = shipmentServiceClient
                            .findAll(new ShipmentSearchRequest( null, w.id(), null))
                            .getContent().stream()
                            .collect(Collectors.groupingBy(ShipmentResponse::type, Collectors.counting()));
                    return new StatisticsResponse.WarehouseStats(w.id(), w.city(), shipmentsByType);
                })
                .toList();

        List<Long> top3Routes = allShipments.stream()
                .filter(s -> s.routeId() != null)
                .collect(Collectors.groupingBy(ShipmentResponse::routeId, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        return new StatisticsResponse(
                0, 0, 0, 0,
                transportStats,
                warehouseStats,
                top3Routes
        );
    }
}
