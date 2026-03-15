package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.CreateRouteRequest;
import dev.honcharov.poirslogisticscompany.dto.response.RouteResponse;
import dev.honcharov.poirslogisticscompany.entity.Route;
import dev.honcharov.poirslogisticscompany.entity.RouteStop;
import dev.honcharov.poirslogisticscompany.entity.Warehouse;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.RouteMapper;
import dev.honcharov.poirslogisticscompany.repository.RouteRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final WarehouseRepository warehouseRepository;
    private final RouteRepository routeRepository;
    private final RouteMapper routeMapper;

    @Override
    public List<RouteResponse> findAll() {
        return routeRepository.findAll().stream()
                .map(routeMapper::toResponse)
                .toList();
    }

    @Override
    public RouteResponse findById(Long id) {
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Route not found with id: " + id));
        return routeMapper.toResponse(route);
    }

    @Override
    public RouteResponse create(CreateRouteRequest dto) {
        List<RouteStop> routeStops = dto.routeStops().stream()
                .map(rs -> {
                    Warehouse warehouse = warehouseRepository.findById(rs.warehouseId())
                            .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + rs.warehouseId()));

                    return new RouteStop(rs.stopOrder(), warehouse);
                })
                .collect(Collectors.toList());

        Route route = Route.builder()
                .stops(routeStops)
                .build();

        return routeMapper.toResponse(routeRepository.save(route));
    }
}
