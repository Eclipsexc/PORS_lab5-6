package dev.honcharov.warehouse.dto.request.search;

import dev.honcharov.warehouse.entity.enums.OperatedCities;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WarehouseSearchRequest {
    private OperatedCities city;
}
