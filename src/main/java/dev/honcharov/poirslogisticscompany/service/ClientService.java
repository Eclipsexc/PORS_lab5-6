package dev.honcharov.poirslogisticscompany.service;

import dev.honcharov.poirslogisticscompany.dto.ClientDto;
import dev.honcharov.poirslogisticscompany.model.Client;

import java.util.List;

public interface ClientService {

    List<Client> findAll();

    Client findById(Long id);

    Client findByEmail(String email);

    Client create(ClientDto dto);

    Client update(
            Long id,
            ClientDto dto
    );

    void delete(Long id);
}
