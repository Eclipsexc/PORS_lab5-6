package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.RouteDto;
import dev.honcharov.poirslogisticscompany.model.Route;
import dev.honcharov.poirslogisticscompany.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/api/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    @GetMapping
    public ResponseEntity<List<Route>> getAll() {
        return ResponseEntity.ok(routeService.findAll());
    }

    @GetMapping("/shipment/{shipmentUUID}")
    public ResponseEntity<Route> getByShipmentUUID(
            @PathVariable UUID shipmentUUID
    ) {
        return ResponseEntity.ok(routeService.findByShipmentUUID(shipmentUUID));
    }

    @PostMapping
    public ResponseEntity<Route> create(
            @RequestBody RouteDto dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(routeService.create(dto));
    }

    @PutMapping("/shipment/{shipmentUUID}")
    public ResponseEntity<Route> update(
            @PathVariable UUID shipmentUUID,
            @RequestBody RouteDto dto
    ) {
        return ResponseEntity.ok(routeService.update(shipmentUUID, dto));
    }

    @DeleteMapping("/shipment/{shipmentUUID}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID shipmentUUID
    ) {
        routeService.delete(shipmentUUID);
        return ResponseEntity
                .noContent()
                .build();
    }
}
