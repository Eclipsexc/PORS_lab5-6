package dev.honcharov.poirslogisticscompany.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RouteStop {

    private int stopOrder;

    private Warehouse warehouse;
}
