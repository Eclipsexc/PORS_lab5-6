package dev.honcharov.poirslogisticscompany.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class Route {

    private Long id;

    private List<RouteStop> stops;
}
