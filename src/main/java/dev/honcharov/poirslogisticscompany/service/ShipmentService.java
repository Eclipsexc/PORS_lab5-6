package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.CreateShipmentRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;

import java.util.List;
import java.util.UUID;

public interface ShipmentService {

    List<ShipmentResponse> getAll();

    ShipmentResponse findByUUID(UUID shipmentUUID);

    List<ShipmentResponse> findSentByClientId(Long clientId);

    List<ShipmentResponse> findReceivedByClientId(Long clientId);

    ShipmentResponse create(CreateShipmentRequest dto);
}
