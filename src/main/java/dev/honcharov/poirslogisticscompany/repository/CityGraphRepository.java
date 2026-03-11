package dev.honcharov.poirslogisticscompany.repository;

import dev.honcharov.poirslogisticscompany.entity.OperatedCities;
import dev.honcharov.poirslogisticscompany.entity.Road;

import java.util.List;
import java.util.Map;

public interface CityGraphRepository {

    Map<OperatedCities, List<Road>> getCityGraph();

    List<Road> findListOfRoadsByOperatedCities(OperatedCities city);

}
