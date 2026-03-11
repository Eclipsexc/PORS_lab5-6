package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.CreateClientRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ClientResponse;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.ClientMapper;
import dev.honcharov.poirslogisticscompany.entity.Client;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import dev.honcharov.poirslogisticscompany.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public List<ClientResponse> findAll() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toResponse)
                .toList();
    }

    @Override
    public ClientResponse findById(
            Long id
    ) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + id));
        return clientMapper.toResponse(client);
    }

    @Override
    public ClientResponse findByEmail(
            String email
    ) {
        Client client = clientRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Client not found with email: " + email));
        return clientMapper.toResponse(client);
    }

    @Override
    public ClientResponse create(
            CreateClientRequest dto
    ) {
        Client client = Client.builder()
                .email(dto.email())
                .firstName(dto.firstName())
                .lastName(dto.lastName())
                .phoneNumber(dto.phoneNumber())
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build();
        return clientMapper.toResponse(clientRepository.save(client));
    }
}
