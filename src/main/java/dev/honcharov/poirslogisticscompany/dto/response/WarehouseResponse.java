package dev.honcharov.poirslogisticscompany.dto.response;

import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;

import java.util.Map;

public record WarehouseResponse(
        Long id,
        OperatedCities city,
        Map<ShipmentType, Integer> capacity
){
}
