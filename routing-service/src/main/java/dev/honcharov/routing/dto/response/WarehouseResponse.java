package dev.honcharov.routing.dto.response;

import dev.honcharov.routing.entity.enums.OperatedCities;

public record WarehouseResponse(Long id, OperatedCities city) {
}
