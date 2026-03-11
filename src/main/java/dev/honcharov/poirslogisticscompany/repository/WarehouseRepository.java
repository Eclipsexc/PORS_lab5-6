package dev.honcharov.poirslogisticscompany.repository;

import dev.honcharov.poirslogisticscompany.entity.Warehouse;

import java.util.List;
import java.util.Optional;

public interface WarehouseRepository {

    List<Warehouse> findAll();

    Optional<Warehouse> findById(Long id);

    Warehouse save(Warehouse warehouse);
}
