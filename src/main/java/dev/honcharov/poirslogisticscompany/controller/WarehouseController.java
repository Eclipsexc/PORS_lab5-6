package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.WarehouseDto;
import dev.honcharov.poirslogisticscompany.model.Warehouse;
import dev.honcharov.poirslogisticscompany.service.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAll() {
        return ResponseEntity.ok(warehouseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(warehouseService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Warehouse> create(
            @RequestBody WarehouseDto dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(warehouseService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> update(
            @PathVariable Long id,
            @RequestBody WarehouseDto dto
    ) {
        return ResponseEntity.ok(warehouseService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        warehouseService.delete(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}
