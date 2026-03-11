package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.CreateShipmentRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;

import java.util.List;
import java.util.UUID;

public interface ShipmentService {

    List<ShipmentResponse> getAll();

    ShipmentResponse getByUUID(UUID shipmentUUID);

    List<ShipmentResponse> getSentByClientId(Long clientId);

    List<ShipmentResponse> getReceivedByClientId(Long clientId);

    ShipmentResponse create(CreateShipmentRequest dto);
}
