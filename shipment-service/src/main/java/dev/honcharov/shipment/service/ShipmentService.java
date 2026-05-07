package dev.honcharov.shipment.service;

import dev.honcharov.shipment.dto.request.create.CreateShipmentRequest;
import dev.honcharov.shipment.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.shipment.dto.request.update.UpdateShipmentStatus;
import dev.honcharov.shipment.dto.response.ShipmentPositionResponse;
import dev.honcharov.shipment.dto.response.ShipmentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface ShipmentService {
    List<ShipmentResponse> getAll();

    Page<ShipmentResponse> findAll(
            ShipmentSearchRequest searchRequest,
            Pageable pageable
    );

    ShipmentResponse findByUUID(UUID shipmentUUID);

    ShipmentPositionResponse getCurrentPosition(UUID shipmentUUID);

    ShipmentResponse create(CreateShipmentRequest dto);

    void updateStatus(
            UUID shipmentUUID,
            UpdateShipmentStatus dto
    );

    void assignTransport(
            UUID shipmentUUID,
            String transportRegistrationNumber
    );

    void arriveToNextWarehouse(UUID shipmentUUID);

    void delete(UUID shipmentUUID);
}
