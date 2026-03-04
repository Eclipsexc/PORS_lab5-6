package dev.honcharov.poirslogisticscompany.controller;

import dev.honcharov.poirslogisticscompany.dto.ClientDto;
import dev.honcharov.poirslogisticscompany.model.Client;
import dev.honcharov.poirslogisticscompany.service.ClientService;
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
    public ResponseEntity<List<Client>> getAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> getById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @GetMapping("/{email}")
    public ResponseEntity<Client> getByEmail(
            @PathVariable String email
    ) {
        return ResponseEntity.ok(clientService.findByEmail(email));
    }

    @PostMapping
    public ResponseEntity<Client> create(
            @RequestBody ClientDto dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Client> update(
            @PathVariable Long id,
            @RequestBody ClientDto dto
    ) {
        return ResponseEntity.ok(clientService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        clientService.delete(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}
