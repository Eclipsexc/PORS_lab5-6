package dev.honcharov.poirslogisticscompany.repository.impl;

import dev.honcharov.poirslogisticscompany.entity.Route;
import dev.honcharov.poirslogisticscompany.repository.RouteRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class RouteRepositoryInMemory implements RouteRepository {

    private List<Route> database;
    private AtomicLong idSequence;

    public RouteRepositoryInMemory() {
        database = new CopyOnWriteArrayList<>();
        idSequence = new AtomicLong(1);
    }

    @Override
    public List<Route> findAll() {
        return database;
    }

    @Override
    public Optional<Route> findById(Long id) {
        return database.stream()
                .filter(w -> w.getId().equals(id))
                .findFirst();
    }

    @Override
    public Route save(Route route) {
        route.setId(idSequence.getAndIncrement());
        database.add(route);
        return route;
    }
}
