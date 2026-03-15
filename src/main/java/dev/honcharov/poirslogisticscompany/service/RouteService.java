package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.CreateRouteRequest;
import dev.honcharov.poirslogisticscompany.dto.response.RouteResponse;

import java.util.List;

public interface RouteService {

    List<RouteResponse> findAll();

    RouteResponse findById(Long id);

    RouteResponse create(CreateRouteRequest dto);
}
