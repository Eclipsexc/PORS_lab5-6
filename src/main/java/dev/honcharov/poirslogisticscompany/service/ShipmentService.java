package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.CreateShipmentRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;

import java.util.List;
import java.util.UUID;

public interface ShipmentService {

    List<ShipmentResponse> findAll();

    ShipmentResponse findByUUID(UUID shipmentUUID);

    List<ShipmentResponse> findAllByClientId(Long clientId);

    ShipmentResponse create(CreateShipmentRequest dto);
}
