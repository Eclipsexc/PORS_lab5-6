package dev.honcharov.warehouse.mapper;

import dev.honcharov.warehouse.dto.response.WarehouseResponse;
import dev.honcharov.warehouse.entity.Warehouse;
import org.springframework.stereotype.Component;

@Component
public class WarehouseMapper {

    public WarehouseResponse toResponse(Warehouse warehouse) {
        if (warehouse == null) return null;
        return new WarehouseResponse(warehouse.getId(), warehouse.getCity(), warehouse.getCapacity());
    }
}
