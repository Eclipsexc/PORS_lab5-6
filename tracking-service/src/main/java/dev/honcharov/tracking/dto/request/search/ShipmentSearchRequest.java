package dev.honcharov.tracking.dto.request.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ShipmentSearchRequest {
    private Long receiverId;
    private Long currentWarehouseId;
    private String currentTransportId;
}
