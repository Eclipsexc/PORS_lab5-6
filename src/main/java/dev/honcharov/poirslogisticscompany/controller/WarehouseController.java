package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateWarehouseRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.WarehouseSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateWarehouseRequest;
import dev.honcharov.poirslogisticscompany.dto.response.WarehouseResponse;
import dev.honcharov.poirslogisticscompany.service.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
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
    public ResponseEntity<List<WarehouseResponse>> findAll() {
        return ResponseEntity.ok(warehouseService.findAll());
    }

    @GetMapping("/paged")
    public ResponseEntity<Page<WarehouseResponse>> findAll(
            WarehouseSearchRequest searchRequest,
            @PageableDefault(sort = "id") Pageable pageable
    ) {
        return ResponseEntity.ok(warehouseService.findAll(searchRequest, pageable));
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

    @PutMapping("/{id}")
    public ResponseEntity<WarehouseResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid UpdateWarehouseRequest dto
    ) {
        return ResponseEntity.ok(warehouseService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        warehouseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
