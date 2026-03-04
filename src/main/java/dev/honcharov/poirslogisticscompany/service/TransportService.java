package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.TransportDto;
import dev.honcharov.poirslogisticscompany.model.Transport;

import java.util.List;

public interface TransportService {

    List<Transport> findAll();

    Transport findByRegistrationNumber(String registrationNumber);

    Transport create(TransportDto dto);

    Transport update(
            String registrationNumber,
            TransportDto dto
    );

    void delete(String registrationNumber);
}
