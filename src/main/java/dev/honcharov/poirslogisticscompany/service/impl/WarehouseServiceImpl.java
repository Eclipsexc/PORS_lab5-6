package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.AddressDto;
import dev.honcharov.poirslogisticscompany.dto.WarehouseDto;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.model.Address;
import dev.honcharov.poirslogisticscompany.model.Warehouse;
import dev.honcharov.poirslogisticscompany.repository.WarehouseRepository;
import dev.honcharov.poirslogisticscompany.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;

    @Override
    public List<Warehouse> findAll() {
        return warehouseRepository.findAll();
    }

    @Override
    public Warehouse findById(
            Long id
    ) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Warehouse not found with id: " + id));
    }

    @Override
    public Warehouse create(
            WarehouseDto dto
    ) {
        Warehouse warehouse = Warehouse.builder()
                .address(mapAddress(dto.address()))
                .build();
        return warehouseRepository.save(warehouse);
    }

    @Override
    public Warehouse update(
            Long id,
            WarehouseDto dto
    ) {
        Warehouse existing = findById(id);
        existing.setAddress(mapAddress(dto.address()));
        return warehouseRepository.save(existing);
    }

    @Override
    public void delete(
            Long id
    ) {
        if (!warehouseRepository.existsById(id)) {
            throw new NotFoundException("Warehouse not found with id: " + id);
        }
        warehouseRepository.deleteById(id);
    }

    private Address mapAddress(AddressDto dto) {
        if (dto == null) {
            return null;
        }
        return Address.builder()
                .country(dto.country())
                .region(dto.region())
                .city(dto.city())
                .street(dto.street())
                .houseNumber(dto.houseNumber())
                .build();
    }
}
