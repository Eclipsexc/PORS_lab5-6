package dev.honcharov.tracking.service;

import dev.honcharov.tracking.dto.request.create.CreateTransportRequest;
import dev.honcharov.tracking.dto.request.search.TransportSearchRequest;
import dev.honcharov.tracking.dto.request.update.UpdateTransportRequest;
import dev.honcharov.tracking.dto.response.TransportResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface TransportService {
    List<TransportResponse> findAll();

    Page<TransportResponse> findAll(
            TransportSearchRequest searchRequest,
            Pageable pageable
    );

    TransportResponse findByRegistrationNumber(String registrationNumber);

    TransportResponse create(CreateTransportRequest dto);

    TransportResponse update(
            String registrationNumber,
            UpdateTransportRequest dto
    );

    TransportResponse updateLocation(String registrationNumber);

    TransportResponse assignShipment(
            String registrationNumber,
            UUID shipmentUUID
    );

    void delete(String registrationNumber);
}
