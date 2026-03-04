package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.RouteDto;
import dev.honcharov.poirslogisticscompany.model.Route;

import java.util.List;
import java.util.UUID;

public interface RouteService {

    List<Route> findAll();

    Route findByShipmentUUID(UUID shipmentUUID);

    Route create(RouteDto dto);

    Route update(
            UUID shipmentUUID,
            RouteDto dto
    );

    void delete(UUID shipmentUUID);
}
