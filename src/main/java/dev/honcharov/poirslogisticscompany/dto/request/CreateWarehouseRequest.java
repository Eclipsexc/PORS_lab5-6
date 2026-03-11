package dev.honcharov.poirslogisticscompany.dto.request;

import dev.honcharov.poirslogisticscompany.model.OperatedCities;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreateWarehouseRequest(

        @NotNull(message = "Operated city required")
        OperatedCities city

) {}
