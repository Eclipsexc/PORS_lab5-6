package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateClientRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.ClientSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateClientRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ClientResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ClientService {

    List<ClientResponse> findAll();

    Page<ClientResponse> findAll(ClientSearchRequest searchRequest, Pageable pageable);

    ClientResponse findById(Long id);

    ClientResponse create(CreateClientRequest dto);

    ClientResponse update(Long id, UpdateClientRequest dto);

    void delete(Long id);
}
