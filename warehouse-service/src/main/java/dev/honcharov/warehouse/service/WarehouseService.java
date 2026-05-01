package dev.honcharov.warehouse.service;

import dev.honcharov.warehouse.dto.request.create.CreateWarehouseRequest;
import dev.honcharov.warehouse.dto.request.search.WarehouseSearchRequest;
import dev.honcharov.warehouse.dto.request.update.UpdateWarehouseRequest;
import dev.honcharov.warehouse.dto.response.WarehouseResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WarehouseService {
    List<WarehouseResponse> findAll();

    Page<WarehouseResponse> findAll(
            WarehouseSearchRequest searchRequest,
            Pageable pageable
    );

    WarehouseResponse findById(Long id);

    WarehouseResponse create(CreateWarehouseRequest dto);

    WarehouseResponse update(
            Long id,
            UpdateWarehouseRequest dto
    );

    void delete(Long id);
}
