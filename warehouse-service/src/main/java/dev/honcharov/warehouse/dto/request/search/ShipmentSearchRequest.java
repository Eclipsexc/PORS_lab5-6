package dev.honcharov.warehouse.dto.request.search;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentSearchRequest {
    private Long currentWarehouseId;
}
