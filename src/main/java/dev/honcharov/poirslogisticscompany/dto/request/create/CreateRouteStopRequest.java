package dev.honcharov.poirslogisticscompany.dto.request.create;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateRouteStopRequest(

        @NotNull(message = "Stop order is required")
        @Min(value = 1, message = "Stop order must be bigger than 0")
        int stopOrder,

        @NotNull(message = "Warehouse id is required")
        Long warehouseId
) {
}
