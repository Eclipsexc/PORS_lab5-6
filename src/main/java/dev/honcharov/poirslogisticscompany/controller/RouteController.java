package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateRouteRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.RouteSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.response.RouteResponse;
import dev.honcharov.poirslogisticscompany.service.RouteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    @GetMapping
    public ResponseEntity<List<RouteResponse>> findAll() {
        return ResponseEntity.ok(routeService.findAll());
    }

    @GetMapping("/by_params")
    public ResponseEntity<Page<RouteResponse>> findAll(
            RouteSearchRequest searchRequest,
            @PageableDefault(sort = "id") Pageable pageable
    ) {
        return ResponseEntity.ok(routeService.findAll(searchRequest, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RouteResponse> findById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(routeService.findById(id));
    }

    @PostMapping
    public ResponseEntity<RouteResponse> create(
            @RequestBody @Valid CreateRouteRequest dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(routeService.create(dto));
    }

    @PostMapping("/{id}/optimize")
    public ResponseEntity<RouteResponse> optimize(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(routeService.optimizeRoute(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        routeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
