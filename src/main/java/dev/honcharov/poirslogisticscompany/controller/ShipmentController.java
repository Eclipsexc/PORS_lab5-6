package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.ShipmentDto;
import dev.honcharov.poirslogisticscompany.model.Shipment;
import dev.honcharov.poirslogisticscompany.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/api/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    @GetMapping
    public ResponseEntity<List<Shipment>> getAll() {
        return ResponseEntity.ok(shipmentService.findAll());
    }

    @GetMapping("/{shipmentUUID}")
    public ResponseEntity<Shipment> getByUUID(
            @PathVariable UUID shipmentUUID
    ) {
        return ResponseEntity.ok(shipmentService.findByUUID(shipmentUUID));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Shipment>> getByClientId(
            @PathVariable Long clientId
    ) {
        return ResponseEntity.ok(shipmentService.findAllByClientId(clientId));
    }

    @PostMapping
    public ResponseEntity<Shipment> create(
            @RequestBody ShipmentDto dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(shipmentService.create(dto));
    }

    @PutMapping("/{shipmentUUID}")
    public ResponseEntity<Shipment> update(
            @PathVariable UUID shipmentUUID,
            @RequestBody ShipmentDto dto
    ) {
        return ResponseEntity.ok(shipmentService.update(shipmentUUID, dto));
    }

    @DeleteMapping("/{shipmentUUID}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID shipmentUUID
    ) {
        shipmentService.delete(shipmentUUID);
        return ResponseEntity
                .noContent()
                .build();
    }
}
