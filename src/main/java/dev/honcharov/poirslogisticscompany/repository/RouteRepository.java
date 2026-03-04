package dev.honcharov.poirslogisticscompany.repository;

import dev.honcharov.poirslogisticscompany.model.Route;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RouteRepository {

    List<Route> findAll();

    Optional<Route> findByShipmentUUID(UUID shipmentUUID);

    Route save(Route route);

    void deleteByShipmentId(Long shipmentId);

    boolean existsByShipmentId(Long shipmentId);
}
