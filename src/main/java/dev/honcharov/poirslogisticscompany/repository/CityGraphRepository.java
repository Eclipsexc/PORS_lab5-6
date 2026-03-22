package dev.honcharov.poirslogisticscompany.repository;

import dev.honcharov.poirslogisticscompany.entity.Road;
import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;

import java.util.List;
import java.util.Map;

public interface CityGraphRepository {

    Map<OperatedCities, List<Road>> getCityGraph();

    List<Road> findListOfRoadsByOperatedCities(OperatedCities city);

}
