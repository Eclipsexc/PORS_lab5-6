package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.CreateTransportRequest;
import dev.honcharov.poirslogisticscompany.dto.response.TransportResponse;
import dev.honcharov.poirslogisticscompany.entity.Transport;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.TransportMapper;
import dev.honcharov.poirslogisticscompany.repository.TransportRepository;
import dev.honcharov.poirslogisticscompany.service.TransportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransportServiceImpl implements TransportService {

    private final TransportRepository transportRepository;
    private final TransportMapper transportMapper;

    @Override
    public List<TransportResponse> findAll() {
        return transportRepository.findAll().stream()
                .map(transportMapper::toResponse)
                .toList();
    }

    @Override
    public TransportResponse findByRegistrationNumber(
            String registrationNumber
    ) {
        Transport transport = transportRepository.findByRegistrationNumber(registrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + registrationNumber));
        return transportMapper.toResponse(transport);
    }

    @Override
    public TransportResponse create(
            CreateTransportRequest dto
    ) {
        Transport transport = Transport.builder()
                .registrationNumber(dto.registrationNumber())
                .overallLoadCapacityInKg(dto.overallLoadCapacityInKg())
                .currentlyTransportedShipments(new ArrayList<>())
                .build();

        return transportMapper.toResponse(transportRepository.save(transport));
    }
}
