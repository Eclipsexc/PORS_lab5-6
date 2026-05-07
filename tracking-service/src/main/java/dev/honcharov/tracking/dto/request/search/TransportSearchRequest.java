package dev.honcharov.tracking.dto.request.search;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransportSearchRequest {
    private String registrationNumber;
    private Long warehouseId;
}
