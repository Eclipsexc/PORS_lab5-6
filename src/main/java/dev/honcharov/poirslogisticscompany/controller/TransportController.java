package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateTransportRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.TransportSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateTransportRequest;
import dev.honcharov.poirslogisticscompany.dto.response.TransportResponse;
import dev.honcharov.poirslogisticscompany.service.TransportService;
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
@RequestMapping("/api/transports")
@RequiredArgsConstructor
public class TransportController {

    private final TransportService transportService;

    @GetMapping
    public ResponseEntity<List<TransportResponse>> findAll() {
        return ResponseEntity.ok(transportService.findAll());
    }

    @GetMapping("/by_params")
    public ResponseEntity<Page<TransportResponse>> findAll(
            TransportSearchRequest searchRequest,
            @PageableDefault(sort = "registrationNumber") Pageable pageable
    ) {
        return ResponseEntity.ok(transportService.findAll(searchRequest, pageable));
    }

    @GetMapping("/{registrationNumber}")
    public ResponseEntity<TransportResponse> findByRegistrationNumber(
            @PathVariable String registrationNumber
    ) {
        return ResponseEntity.ok(transportService.findByRegistrationNumber(registrationNumber));
    }

    @PostMapping
    public ResponseEntity<TransportResponse> create(
            @RequestBody @Valid CreateTransportRequest dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(transportService.create(dto));
    }

    @PutMapping("/{registrationNumber}")
    public ResponseEntity<TransportResponse> update(
            @PathVariable String registrationNumber,
            @RequestBody @Valid UpdateTransportRequest dto
    ) {
        return ResponseEntity.ok(transportService.update(registrationNumber, dto));
    }

    @PatchMapping("/{registrationNumber}/location")
    public ResponseEntity<TransportResponse> updateLocation(
            @PathVariable String registrationNumber
    ) {
        return ResponseEntity.ok(transportService.updateLocation(registrationNumber));
    }

    @PatchMapping("/{registrationNumber}/shipments/{shipmentUUID}")
    public ResponseEntity<TransportResponse> assignShipment(
            @PathVariable String registrationNumber,
            @PathVariable UUID shipmentUUID
    ) {
        return ResponseEntity.ok(transportService.assignShipment(registrationNumber, shipmentUUID));
    }

    @DeleteMapping("/{registrationNumber}")
    public ResponseEntity<Void> delete(
            @PathVariable String registrationNumber
    ) {
        transportService.delete(registrationNumber);
        return ResponseEntity.noContent().build();
    }
}
