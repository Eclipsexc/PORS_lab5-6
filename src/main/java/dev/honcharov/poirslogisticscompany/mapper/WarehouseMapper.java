package dev.honcharov.poirslogisticscompany.mapper;

import dev.honcharov.poirslogisticscompany.dto.response.WarehouseResponse;
import dev.honcharov.poirslogisticscompany.model.Warehouse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
public class WarehouseMapper {

    public WarehouseResponse toResponse(Warehouse warehouse) {
        if (warehouse == null) return null;
        return new WarehouseResponse(warehouse.getId(), warehouse.getCity());
    }
}
