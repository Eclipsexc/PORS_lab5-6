package dev.honcharov.shipment.controller;

import dev.honcharov.shipment.dto.request.create.CreateShipmentRequest;
import dev.honcharov.shipment.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.shipment.dto.request.update.UpdateShipmentStatus;
import dev.honcharov.shipment.dto.response.ShipmentPositionResponse;
import dev.honcharov.shipment.dto.response.ShipmentResponse;
import dev.honcharov.shipment.service.ShipmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    @GetMapping
    public ResponseEntity<List<ShipmentResponse>> findAll() {
        return ResponseEntity.ok(shipmentService.getAll());
    }

    @GetMapping("/by_params")
    public ResponseEntity<Page<ShipmentResponse>> findAll(
            ShipmentSearchRequest searchRequest,
            @PageableDefault(sort = "shipmentUUID") Pageable pageable
    ) {
        return ResponseEntity.ok(shipmentService.findAll(searchRequest, pageable));
    }

    @GetMapping("/{shipmentUUID}")
    public ResponseEntity<ShipmentResponse> findByUUID(@PathVariable UUID shipmentUUID) {
        return ResponseEntity.ok(shipmentService.findByUUID(shipmentUUID));
    }

    @GetMapping("/{shipmentUUID}/arrive")
    public ResponseEntity<Void> arriveToNextWarehouse(@PathVariable UUID shipmentUUID) {
        shipmentService.arriveToNextWarehouse(shipmentUUID);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{shipmentUUID}/assign/{transportRegistrationNumber}")
    public ResponseEntity<Void> assignTransport(
            @PathVariable UUID shipmentUUID,
            @PathVariable String transportRegistrationNumber
    ) {
        shipmentService.assignTransport(shipmentUUID, transportRegistrationNumber);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{shipmentUUID}/position")
    public ResponseEntity<ShipmentPositionResponse> getCurrentPosition(@PathVariable UUID shipmentUUID) {
        return ResponseEntity.ok(shipmentService.getCurrentPosition(shipmentUUID));
    }

    @PostMapping
    public ResponseEntity<ShipmentResponse> create(@RequestBody @Valid CreateShipmentRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(shipmentService.create(dto));
    }

    @PatchMapping("/{shipmentUUID}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable UUID shipmentUUID,
            @RequestBody UpdateShipmentStatus dto
    ) {
        shipmentService.updateStatus(shipmentUUID, dto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{shipmentUUID}")
    public ResponseEntity<Void> delete(@PathVariable UUID shipmentUUID) {
        shipmentService.delete(shipmentUUID);
        return ResponseEntity.noContent().build();
    }
}
