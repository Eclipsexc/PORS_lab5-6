package dev.honcharov.poirslogisticscompany.dto.response;

import dev.honcharov.poirslogisticscompany.model.OperatedCities;

public record WarehouseResponse(
        Long id,
        OperatedCities city
){
}
