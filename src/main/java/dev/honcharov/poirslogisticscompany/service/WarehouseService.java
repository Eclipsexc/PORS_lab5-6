package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.CreateWarehouseRequest;
import dev.honcharov.poirslogisticscompany.dto.response.WarehouseResponse;

import java.util.List;

public interface WarehouseService {

    List<WarehouseResponse> findAll();

    WarehouseResponse findById(Long id);

    WarehouseResponse create(CreateWarehouseRequest dto);
}
