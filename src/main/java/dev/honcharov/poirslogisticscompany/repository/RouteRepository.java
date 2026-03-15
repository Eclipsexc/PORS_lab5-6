package dev.honcharov.poirslogisticscompany.repository;

import dev.honcharov.poirslogisticscompany.entity.Route;

import java.util.List;
import java.util.Optional;

public interface RouteRepository {

    List<Route> findAll();

    Optional<Route> findById(Long id);

    Route save(Route route);
}
