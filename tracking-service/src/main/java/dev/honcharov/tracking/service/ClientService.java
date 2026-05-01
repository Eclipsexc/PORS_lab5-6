package dev.honcharov.tracking.service;

import dev.honcharov.tracking.dto.request.create.CreateClientRequest;
import dev.honcharov.tracking.dto.request.search.ClientSearchRequest;
import dev.honcharov.tracking.dto.request.update.UpdateClientRequest;
import dev.honcharov.tracking.dto.response.ClientResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ClientService {
    List<ClientResponse> findAll();

    Page<ClientResponse> findAll(
            ClientSearchRequest searchRequest,
            Pageable pageable
    );

    ClientResponse findById(Long id);

    ClientResponse create(CreateClientRequest dto);

    ClientResponse update(
            Long id,
            UpdateClientRequest dto
    );

    void delete(Long id);
}
