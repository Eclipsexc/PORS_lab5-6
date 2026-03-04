package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.TransportDto;
import dev.honcharov.poirslogisticscompany.model.Transport;
import dev.honcharov.poirslogisticscompany.service.TransportService;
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
    public ResponseEntity<List<Transport>> getAll() {
        return ResponseEntity.ok(transportService.findAll());
    }

    @GetMapping("/{registrationNumber}")
    public ResponseEntity<Transport> getByRegistrationNumber(
            @PathVariable String registrationNumber
    ) {
        return ResponseEntity.ok(transportService.findByRegistrationNumber(registrationNumber));
    }

    @PostMapping
    public ResponseEntity<Transport> create(
            @RequestBody TransportDto dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(transportService.create(dto));
    }

    @PutMapping("/{registrationNumber}")
    public ResponseEntity<Transport> update(
            @PathVariable String registrationNumber,
            @RequestBody TransportDto dto
    ) {
        return ResponseEntity.ok(transportService.update(registrationNumber, dto));
    }

    @DeleteMapping("/{registrationNumber}")
    public ResponseEntity<Void> delete(
            @PathVariable String registrationNumber
    ) {
        transportService.delete(registrationNumber);
        return ResponseEntity
                .noContent()
                .build();
    }
}
