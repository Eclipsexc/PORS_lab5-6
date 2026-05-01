package dev.honcharov.warehouse.service.impl;

import dev.honcharov.warehouse.client.ShipmentServiceClient;
import dev.honcharov.warehouse.client.TrackingServiceClient;
import dev.honcharov.warehouse.dto.request.create.CreateWarehouseRequest;
import dev.honcharov.warehouse.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.warehouse.dto.request.search.TransportSearchRequest;
import dev.honcharov.warehouse.dto.request.search.WarehouseSearchRequest;
import dev.honcharov.warehouse.dto.request.update.UpdateWarehouseRequest;
import dev.honcharov.warehouse.dto.response.ShipmentResponse;
import dev.honcharov.warehouse.dto.response.TransportResponse;
import dev.honcharov.warehouse.dto.response.WarehouseResponse;
import dev.honcharov.warehouse.entity.Warehouse;
import dev.honcharov.warehouse.exception.CannotDeleteException;
import dev.honcharov.warehouse.exception.NotFoundException;
import dev.honcharov.warehouse.mapper.WarehouseMapper;
import dev.honcharov.warehouse.repository.WarehouseRepository;
import dev.honcharov.warehouse.repository.specification.WarehouseSpecificationBuilder;
import dev.honcharov.warehouse.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final WarehouseMapper warehouseMapper;
    private final WarehouseSpecificationBuilder specificationBuilder;
    private final ShipmentServiceClient shipmentServiceClient;
    private final TrackingServiceClient trackingServiceClient;

    @Override
    public List<WarehouseResponse> findAll() {
        return warehouseRepository.findAll().stream()
                .map(warehouseMapper::toResponse)
                .toList();
    }

    @Override
    public Page<WarehouseResponse> findAll(
            WarehouseSearchRequest searchRequest,
            Pageable pageable
    ) {
        Specification<Warehouse> spec = specificationBuilder.build(searchRequest);
        return warehouseRepository.findAll(spec, pageable)
                .map(warehouseMapper::toResponse);
    }

    @Cacheable(value = "warehouses", key = "#id")
    @Override
    public WarehouseResponse findById(Long id) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + id));
        return warehouseMapper.toResponse(warehouse);
    }

    @Override
    @Transactional
    @CachePut(value = "warehouses", key = "#result.id")
    public WarehouseResponse create(CreateWarehouseRequest dto) {
        Warehouse warehouse = Warehouse.builder()
                .city(dto.city())
                .capacity(dto.capacity())
                .build();
        return warehouseMapper.toResponse(warehouseRepository.save(warehouse));
    }

    @Override
    @Transactional
    @CachePut(value = "warehouses", key = "#result.id")
    public WarehouseResponse update(
            Long id,
            UpdateWarehouseRequest dto
    ) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + id));

        warehouse.setCity(dto.city());
        warehouse.setCapacity(dto.capacity());

        return warehouseMapper.toResponse(warehouseRepository.save(warehouse));
    }

    @Override
    @Transactional
    @CacheEvict(value = "warehouses", key = "#id")
    public void delete(Long id) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + id));

        var shipmentSearchRequest = new ShipmentSearchRequest(id);
        Page<ShipmentResponse> shipments = shipmentServiceClient.findAll(shipmentSearchRequest);
        if (!shipments.getContent().isEmpty()) {
            throw new CannotDeleteException("Cannot delete warehouse with shipments");
        }

        var transportSearchResponse = new TransportSearchRequest(id);
        Page<TransportResponse> transports = trackingServiceClient.findAll(transportSearchResponse);
        if (!transports.toList().isEmpty()) {
            throw new CannotDeleteException("Cannot delete warehouse with docked transport");
        }

        warehouseRepository.delete(warehouse);
    }
}
