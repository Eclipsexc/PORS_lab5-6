package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.request.CreateShipmentRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ShipmentResponse;
import dev.honcharov.poirslogisticscompany.service.ShipmentService;
import jakarta.validation.Valid;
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
    public ResponseEntity<List<ShipmentResponse>> findAll() {
        return ResponseEntity.ok(shipmentService.getAll());
    }

    @GetMapping("/{shipmentUUID}")
    public ResponseEntity<ShipmentResponse> findByUUID(
            @PathVariable UUID shipmentUUID
    ) {
        return ResponseEntity.ok(shipmentService.findByUUID(shipmentUUID));
    }

    @GetMapping("/sent/{clientId}")
    public ResponseEntity<List<ShipmentResponse>> findSentByClientId(
            @PathVariable Long clientId
    ) {
        return ResponseEntity.ok(shipmentService.findSentByClientId(clientId));
    }

    @GetMapping("/received/{clientId}")
    public ResponseEntity<List<ShipmentResponse>> findReceivedByClientId(
            @PathVariable Long clientId
    ) {
        return ResponseEntity.ok(shipmentService.findReceivedByClientId(clientId));
    }

    @PostMapping
    public ResponseEntity<ShipmentResponse> create(
            @RequestBody @Valid CreateShipmentRequest dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(shipmentService.create(dto));
    }
}
