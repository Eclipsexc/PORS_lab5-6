package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateWarehouseRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.WarehouseSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateWarehouseRequest;
import dev.honcharov.poirslogisticscompany.dto.response.WarehouseResponse;
import dev.honcharov.poirslogisticscompany.entity.Warehouse;
import dev.honcharov.poirslogisticscompany.exception.CannotDeleteException;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.WarehouseMapper;
import dev.honcharov.poirslogisticscompany.repository.TransportRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.repository.specification.WarehouseSpecificationBuilder;
import dev.honcharov.poirslogisticscompany.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final TransportRepository transportRepository;
    private final WarehouseMapper warehouseMapper;
    private final WarehouseSpecificationBuilder specificationBuilder;

    @Override
    public List<WarehouseResponse> findAll() {
        return warehouseRepository.findAll().stream()
                .map(warehouseMapper::toResponse)
                .toList();
    }

    @Override
    public Page<WarehouseResponse> findAll(WarehouseSearchRequest searchRequest, Pageable pageable) {
        Specification<Warehouse> spec = specificationBuilder.build(searchRequest);
        return warehouseRepository.findAll(spec, pageable)
                .map(warehouseMapper::toResponse);
    }

    @Override
    public WarehouseResponse findById(Long id) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + id));
        return warehouseMapper.toResponse(warehouse);
    }

    @Override
    @Transactional
    public WarehouseResponse create(CreateWarehouseRequest dto) {
        Warehouse warehouse = Warehouse.builder()
                .city(dto.city())
                .capacity(dto.capacity())
                .build();
        return warehouseMapper.toResponse(warehouseRepository.save(warehouse));
    }

    @Override
    @Transactional
    public WarehouseResponse update(Long id, UpdateWarehouseRequest dto) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + id));

        warehouse.setCity(dto.city());
        warehouse.setCapacity(dto.capacity());

        return warehouseMapper.toResponse(warehouseRepository.save(warehouse));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + id));

        if (!warehouse.getCurrentShipments().isEmpty()) {
            throw new CannotDeleteException("Cannot delete warehouse with shipments");
        }

        if (hasDockedTransport(warehouse.getId())) {
            throw new CannotDeleteException("Cannot delete warehouse with docked transport");
        }

        warehouseRepository.delete(warehouse);
    }

    private boolean hasDockedTransport(Long warehouseId) {
        return transportRepository.findAll().stream()
                .anyMatch(t -> t.getCurrentWarehouse().getId().equals(warehouseId));
    }
}
