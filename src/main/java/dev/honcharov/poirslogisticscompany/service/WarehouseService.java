package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.WarehouseDto;
import dev.honcharov.poirslogisticscompany.model.Warehouse;

import java.util.List;

public interface WarehouseService {

    List<Warehouse> findAll();

    Warehouse findById(Long id);

    Warehouse create(WarehouseDto dto);

    Warehouse update(
            Long id,
            WarehouseDto dto
    );

    void delete(Long id);
}
