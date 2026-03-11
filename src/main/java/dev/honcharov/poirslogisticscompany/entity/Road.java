package dev.honcharov.poirslogisticscompany.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Road {

    private Long id;

    private OperatedCities to;

    private OperatedCities from;

    private double distanceInKilometers;
}
