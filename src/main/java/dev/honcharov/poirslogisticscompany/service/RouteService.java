package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateRouteRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.RouteSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.response.RouteResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RouteService {

    List<RouteResponse> findAll();

    Page<RouteResponse> findAll(RouteSearchRequest searchRequest, Pageable pageable);

    RouteResponse findById(Long id);

    RouteResponse create(CreateRouteRequest dto);

    void delete(Long id);

    RouteResponse optimizeRoute(Long id);
}
