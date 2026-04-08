package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateWarehouseRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.WarehouseSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateWarehouseRequest;
import dev.honcharov.poirslogisticscompany.dto.response.WarehouseResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WarehouseService {

    List<WarehouseResponse> findAll();

    Page<WarehouseResponse> findAll(WarehouseSearchRequest searchRequest, Pageable pageable);

    WarehouseResponse findById(Long id);

    WarehouseResponse create(CreateWarehouseRequest dto);

    WarehouseResponse update(Long id, UpdateWarehouseRequest dto);

    void delete(Long id);
}
