package dev.honcharov.routing.dto.request.create;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateRouteStopRequest(
        @Min(1) int stopOrder,
        @NotNull Long warehouseId
) {
}
