package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.request.CreateClientRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ClientResponse;
import dev.honcharov.poirslogisticscompany.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public ResponseEntity<List<ClientResponse>> getAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> getById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @GetMapping("/{email}")
    public ResponseEntity<ClientResponse> getByEmail(
            @PathVariable String email
    ) {
        return ResponseEntity.ok(clientService.findByEmail(email));
    }

    @PostMapping
    public ResponseEntity<ClientResponse> create(
            @RequestBody @Valid CreateClientRequest dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientService.create(dto));
    }
}
