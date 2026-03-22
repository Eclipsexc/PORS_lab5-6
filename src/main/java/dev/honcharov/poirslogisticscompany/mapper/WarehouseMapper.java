package dev.honcharov.poirslogisticscompany.mapper;

import dev.honcharov.poirslogisticscompany.dto.response.WarehouseResponse;
import dev.honcharov.poirslogisticscompany.entity.Warehouse;
import org.springframework.stereotype.Component;

@Component
public class WarehouseMapper {

    public WarehouseResponse toResponse(Warehouse warehouse) {
        if (warehouse == null) return null;
        return new WarehouseResponse(
                warehouse.getId(),
                warehouse.getCity(),
                warehouse.getCapacity()
        );
    }
}
