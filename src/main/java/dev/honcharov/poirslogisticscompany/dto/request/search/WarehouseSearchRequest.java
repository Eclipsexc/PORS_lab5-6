package dev.honcharov.poirslogisticscompany.dto.request.search;

import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;

public record WarehouseSearchRequest(
    OperatedCities city
) {}
