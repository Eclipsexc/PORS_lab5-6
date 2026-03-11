package dev.honcharov.poirslogisticscompany.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RouteStop {

    private int stopOrder;

    private Warehouse warehouse;
}
