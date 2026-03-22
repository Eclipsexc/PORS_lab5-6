package dev.honcharov.poirslogisticscompany.repository.impl;

import dev.honcharov.poirslogisticscompany.entity.Road;
import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;
import dev.honcharov.poirslogisticscompany.repository.CityGraphRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class CityGraphRepositoryInMemory implements CityGraphRepository {

    private Map<OperatedCities, List<Road>> cityGraph;

    public CityGraphRepositoryInMemory() {
        cityGraph = new EnumMap<>(OperatedCities.class);

        // LVIV
        addBidirectionalRoad(OperatedCities.LVIV, OperatedCities.LUTSK, 154);
        addBidirectionalRoad(OperatedCities.LVIV, OperatedCities.ZHYTOMYR, 408);
        addBidirectionalRoad(OperatedCities.LVIV, OperatedCities.CHERNIVTSI, 272);

        // LUTSK
        addBidirectionalRoad(OperatedCities.LUTSK, OperatedCities.ZHYTOMYR, 300);

        // ZHYTOMYR
        addBidirectionalRoad(OperatedCities.ZHYTOMYR, OperatedCities.KYIV, 140);
        addBidirectionalRoad(OperatedCities.ZHYTOMYR, OperatedCities.CHERNIVTSI, 370);
        addBidirectionalRoad(OperatedCities.ZHYTOMYR, OperatedCities.ODESA, 575);

        // CHERNIVTSI
        addBidirectionalRoad(OperatedCities.CHERNIVTSI, OperatedCities.CHERKASY, 590);

        // KYIV
        addBidirectionalRoad(OperatedCities.KYIV, OperatedCities.SUMY, 350);
        addBidirectionalRoad(OperatedCities.KYIV, OperatedCities.POLTAVA, 343);
        addBidirectionalRoad(OperatedCities.KYIV, OperatedCities.CHERKASY, 202);

        // KHARKIV
        addBidirectionalRoad(OperatedCities.KHARKIV, OperatedCities.SUMY, 185);
        addBidirectionalRoad(OperatedCities.KHARKIV, OperatedCities.POLTAVA, 144);
        addBidirectionalRoad(OperatedCities.KHARKIV, OperatedCities.DNIPRO, 218);
        addBidirectionalRoad(OperatedCities.KHARKIV, OperatedCities.ZAPORIZHIA, 285);

        // CHERKASY
        addBidirectionalRoad(OperatedCities.CHERKASY, OperatedCities.KIROVOGRAD, 190);
        addBidirectionalRoad(OperatedCities.CHERKASY, OperatedCities.ODESA, 455);
        addBidirectionalRoad(OperatedCities.CHERKASY, OperatedCities.POLTAVA, 278);

        // MYKOLAYIV
        addBidirectionalRoad(OperatedCities.MYKOLAIV, OperatedCities.ODESA, 132);
        addBidirectionalRoad(OperatedCities.MYKOLAIV, OperatedCities.KRYVYI_RIH, 224);

        // ZAPORIZHIA
        addBidirectionalRoad(OperatedCities.ZAPORIZHIA, OperatedCities.KRYVYI_RIH, 155);
    }

    private long roadIdCounter = 1;

    private void addBidirectionalRoad(OperatedCities cityA, OperatedCities cityB, double distance) {
        Road roadAtoB = Road.builder()
                .id(roadIdCounter++)
                .from(cityA)
                .to(cityB)
                .distanceInKilometers(distance)
                .build();

        Road roadBtoA = Road.builder()
                .id(roadIdCounter++)
                .from(cityB)
                .to(cityA)
                .distanceInKilometers(distance)
                .build();

        cityGraph.computeIfAbsent(cityA, k -> new ArrayList<>()).add(roadAtoB);
        cityGraph.computeIfAbsent(cityB, k -> new ArrayList<>()).add(roadBtoA);
    }

    @Override
    public Map<OperatedCities, List<Road>> getCityGraph() {
        return cityGraph;
    }

    @Override
    public List<Road> findListOfRoadsByOperatedCities(OperatedCities city) {
        return cityGraph.get(city);
    }
}
