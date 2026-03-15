package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.request.CreateRouteRequest;
import dev.honcharov.poirslogisticscompany.dto.response.RouteResponse;
import dev.honcharov.poirslogisticscompany.service.RouteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    @GetMapping
    public ResponseEntity<List<RouteResponse>> findAll() {
        return ResponseEntity.ok(routeService.findAll());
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
}
