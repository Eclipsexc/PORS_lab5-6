package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateTransportRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.TransportSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateTransportRequest;
import dev.honcharov.poirslogisticscompany.dto.response.TransportResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TransportService {

    List<TransportResponse> findAll();

    Page<TransportResponse> findAll(TransportSearchRequest searchRequest, Pageable pageable);

    TransportResponse findByRegistrationNumber(String registrationNumber);

    TransportResponse create(CreateTransportRequest dto);

    TransportResponse update(String registrationNumber, UpdateTransportRequest dto);

    TransportResponse updateLocation(String registrationNumber);

    TransportResponse assignShipment(String registrationNumber, java.util.UUID shipmentUUID);

    void delete(String registrationNumber);
}
