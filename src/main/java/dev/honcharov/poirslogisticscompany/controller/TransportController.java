package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.request.CreateTransportRequest;
import dev.honcharov.poirslogisticscompany.dto.response.TransportResponse;
import dev.honcharov.poirslogisticscompany.service.TransportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/transports")
@RequiredArgsConstructor
public class TransportController {

    private final TransportService transportService;

    @GetMapping
    public ResponseEntity<List<TransportResponse>> findAll() {
        return ResponseEntity.ok(transportService.findAll());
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
}
