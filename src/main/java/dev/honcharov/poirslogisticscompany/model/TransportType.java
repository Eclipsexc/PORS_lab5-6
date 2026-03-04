package dev.honcharov.poirslogisticscompany.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TransportType {
    TRUCK(1, 1),
    PLANE(2, 0.5),
    SHIP(0.5, 1.5);

    private double costModificator;

    private double timeModificator;
}
