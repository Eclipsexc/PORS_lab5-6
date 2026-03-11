package dev.honcharov.poirslogisticscompany.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Warehouse {

    private Long id;

    private OperatedCities city;
}
