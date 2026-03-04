package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.TransportDto;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.model.Transport;
import dev.honcharov.poirslogisticscompany.model.Warehouse;
import dev.honcharov.poirslogisticscompany.repository.TransportRepository;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.service.TransportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransportServiceImpl implements TransportService {

    private final TransportRepository transportRepository;
    private final WarehouseRepository warehouseRepository;

    @Override
    public List<Transport> findAll() {
        return transportRepository.findAll();
    }

    @Override
    public Transport findByRegistrationNumber(
            String registrationNumber
    ) {
        return transportRepository.findByRegistrationNUmber(registrationNumber)
                .orElseThrow(() -> new NotFoundException("Transport not found with registration number: " + registrationNumber));
    }

    @Override
    public Transport create(
            TransportDto dto
    ) {
        Warehouse currentWarehouse = null;
        if (dto.currentWarehouseId() != null) {
            currentWarehouse = warehouseRepository.findById(dto.currentWarehouseId())
                    .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + dto.currentWarehouseId()));
        }

        Transport transport = Transport.builder()
                .registrationNumber(dto.registrationNumber())
                .currentWarehouse(currentWarehouse)
                .type(dto.type())
                .build();

        return transportRepository.save(transport);
    }

    @Override
    public Transport update(
            String registrationNumber,
            TransportDto dto
    ) {
        Transport existing = findByRegistrationNumber(registrationNumber);

        Warehouse currentWarehouse = null;
        if (dto.currentWarehouseId() != null) {
            currentWarehouse = warehouseRepository.findById(dto.currentWarehouseId())
                    .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + dto.currentWarehouseId()));
        }

        existing.setRegistrationNumber(dto.registrationNumber());
        existing.setCurrentWarehouse(currentWarehouse);
        existing.setType(dto.type());

        return transportRepository.save(existing);
    }

    @Override
    public void delete(
            String registrationNumber
    ) {
        if (!transportRepository.existsByRegistrationNumber(registrationNumber)) {
            throw new NotFoundException("Transport not found with registration number: " + registrationNumber);
        }
        transportRepository.deleteByRegistrationNumber(registrationNumber);
    }
}
