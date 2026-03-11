package dev.honcharov.poirslogisticscompany.dto.request;

import dev.honcharov.poirslogisticscompany.entity.OperatedCities;
import jakarta.validation.constraints.NotNull;

public record CreateWarehouseRequest(

        @NotNull(message = "Operated city required")
        OperatedCities city

) {}
