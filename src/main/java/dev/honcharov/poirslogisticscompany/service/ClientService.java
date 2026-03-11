package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.request.CreateClientRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ClientResponse;

import java.util.List;

public interface ClientService {

    List<ClientResponse> findAll();

    ClientResponse findById(Long id);

    ClientResponse create(CreateClientRequest dto);
}
