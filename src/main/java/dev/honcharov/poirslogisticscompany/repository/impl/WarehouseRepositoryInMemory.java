package dev.honcharov.poirslogisticscompany.repository.impl;

import dev.honcharov.poirslogisticscompany.entity.Warehouse;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class WarehouseRepositoryInMemory implements WarehouseRepository {

    private List<Warehouse> database;
    private AtomicLong idSequence;

    public WarehouseRepositoryInMemory() {
        database = new CopyOnWriteArrayList<>();
        idSequence = new AtomicLong(1);
    }

    @Override
    public List<Warehouse> findAll() {
        return database;
    }

    @Override
    public Optional<Warehouse> findById(Long id) {
        return database.stream()
                .filter(w -> w.getId().equals(id))
                .findFirst();
    }

    @Override
    public Warehouse save(Warehouse warehouse) {
        warehouse.setId(idSequence.getAndIncrement());
        database.add(warehouse);
        return warehouse;
    }
}
