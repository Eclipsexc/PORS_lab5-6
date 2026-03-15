package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.request.CreateWarehouseRequest;
import dev.honcharov.poirslogisticscompany.dto.response.WarehouseResponse;
import dev.honcharov.poirslogisticscompany.service.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    @GetMapping
    public ResponseEntity<List<WarehouseResponse>> findAll() {
        return ResponseEntity.ok(warehouseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseResponse> findById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(warehouseService.findById(id));
    }

    @PostMapping
    public ResponseEntity<WarehouseResponse> create(
            @RequestBody @Valid CreateWarehouseRequest dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(warehouseService.create(dto));
    }
}
