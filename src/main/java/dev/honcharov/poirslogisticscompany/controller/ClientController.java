package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateClientRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.ClientSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateClientRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ClientResponse;
import dev.honcharov.poirslogisticscompany.service.ClientService;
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
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public ResponseEntity<List<ClientResponse>> findAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @GetMapping("/by_params")
    public ResponseEntity<Page<ClientResponse>> findAll(
            ClientSearchRequest searchRequest,
            @PageableDefault(sort = "id") Pageable pageable
    ) {
        return ResponseEntity.ok(clientService.findAll(searchRequest, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> findById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ClientResponse> create(
            @RequestBody @Valid CreateClientRequest dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid UpdateClientRequest dto
    ) {
        return ResponseEntity.ok(clientService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        clientService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
