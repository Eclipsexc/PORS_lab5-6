package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.response.StatisticsResponse;
import dev.honcharov.poirslogisticscompany.entity.Shipment;
import dev.honcharov.poirslogisticscompany.repository.ShipmentRepository;
import dev.honcharov.poirslogisticscompany.repository.TransportRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.service.StatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatisticsServiceImpl implements StatisticsService {

    private final ShipmentRepository shipmentRepository;
    private final TransportRepository transportRepository;
    private final WarehouseRepository warehouseRepository;

    public StatisticsResponse getStatistics() {
        LocalDateTime now = LocalDateTime.now();

        long sentLastDay = shipmentRepository.countBySentAtAfter(now.minusDays(1));
        long sentLast3Days = shipmentRepository.countBySentAtAfter(now.minusDays(3));
        long sentLastWeek = shipmentRepository.countBySentAtAfter(now.minusWeeks(1));
        long sentLastMonth = shipmentRepository.countBySentAtAfter(now.minusMonths(1));

        List<StatisticsResponse.TransportStats> transportStats = transportRepository.findAll().stream()
                .map(t -> new StatisticsResponse.TransportStats(
                        t.getRegistrationNumber(),
                        t.getCurrentlyTransportedShipments().stream()
                                .collect(Collectors.groupingBy(Shipment::getType, Collectors.counting()))
                ))
                .toList();

        List<StatisticsResponse.WarehouseStats> warehouseStats = warehouseRepository.findAll().stream()
                .map(w -> new StatisticsResponse.WarehouseStats(
                        w.getId(),
                        w.getCity(),
                        w.getCurrentShipments().stream()
                                .collect(Collectors.groupingBy(Shipment::getType, Collectors.counting()))
                ))
                .toList();

        List<Long> top3Routes = shipmentRepository.findAll().stream()
                .filter(s -> s.getRoute() != null)
                .collect(Collectors.groupingBy(s -> s.getRoute().getId(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        return new StatisticsResponse(
                sentLastDay, sentLast3Days, sentLastWeek, sentLastMonth,
                transportStats, warehouseStats, top3Routes
        );
    }
}