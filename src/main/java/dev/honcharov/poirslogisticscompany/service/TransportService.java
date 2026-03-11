package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.CreateTransportRequest;
import dev.honcharov.poirslogisticscompany.dto.response.TransportResponse;

import java.util.List;

public interface TransportService {

    List<TransportResponse> findAll();

    TransportResponse findByRegistrationNumber(String registrationNumber);

    TransportResponse create(CreateTransportRequest dto);
}
