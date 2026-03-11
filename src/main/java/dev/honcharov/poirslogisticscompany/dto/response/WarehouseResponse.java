package dev.honcharov.poirslogisticscompany.dto.response;

import dev.honcharov.poirslogisticscompany.entity.OperatedCities;

public record WarehouseResponse(
        Long id,
        OperatedCities city
){
}
