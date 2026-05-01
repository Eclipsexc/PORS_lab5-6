package dev.honcharov.tracking.service.impl;

import dev.honcharov.tracking.client.ShipmentServiceClient;
import dev.honcharov.tracking.dto.request.create.CreateClientRequest;
import dev.honcharov.tracking.dto.request.search.ClientSearchRequest;
import dev.honcharov.tracking.dto.request.search.ShipmentSearchRequest;
import dev.honcharov.tracking.dto.request.update.UpdateClientRequest;
import dev.honcharov.tracking.dto.response.ClientResponse;
import dev.honcharov.tracking.dto.response.ShipmentResponse;
import dev.honcharov.tracking.entity.Client;
import dev.honcharov.tracking.entity.enums.ShipmentStatus;
import dev.honcharov.tracking.exception.AlreadyExistsException;
import dev.honcharov.tracking.exception.CannotDeleteException;
import dev.honcharov.tracking.exception.NotFoundException;
import dev.honcharov.tracking.mapper.ClientMapper;
import dev.honcharov.tracking.repository.ClientRepository;
import dev.honcharov.tracking.repository.specification.ClientSpecificationBuilder;
import dev.honcharov.tracking.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;
    private final ClientSpecificationBuilder specificationBuilder;
    private final ShipmentServiceClient shipmentServiceClient;

    @Override
    public List<ClientResponse> findAll() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toResponse)
                .toList();
    }

    @Override
    public Page<ClientResponse> findAll(
            ClientSearchRequest searchRequest,
            Pageable pageable
    ) {
        Specification<Client> spec = specificationBuilder.build(searchRequest);
        return clientRepository.findAll(spec, pageable)
                .map(clientMapper::toResponse);
    }

    @Override
    public ClientResponse findById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + id));
        return clientMapper.toResponse(client);
    }

    @Override
    @Transactional
    public ClientResponse create(CreateClientRequest dto) {
        if (clientRepository.existsByEmail(dto.email())) {
            throw new AlreadyExistsException("Client with email " + dto.email() + " already exists");
        }

        Client client = Client.builder()
                .email(dto.email())
                .firstName(dto.firstName())
                .lastName(dto.lastName())
                .phoneNumber(dto.phoneNumber())
                .build();
        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Override
    @Transactional
    public ClientResponse update(
            Long id,
            UpdateClientRequest dto
    ) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + id));

        client.setFirstName(dto.firstName());
        client.setLastName(dto.lastName());
        client.setPhoneNumber(dto.phoneNumber());

        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + id));

        var searchRequest = new ShipmentSearchRequest(id, null, null);
        Page<ShipmentResponse> sentShipments = shipmentServiceClient.findAll(searchRequest);
        boolean hasActive = sentShipments.stream()
                .anyMatch(s -> !s.shipmentStatus().equals(ShipmentStatus.CLOSED));
        if (hasActive) {
            throw new CannotDeleteException("Cannot delete client with active shipments");
        }

        clientRepository.delete(client);
    }
}
