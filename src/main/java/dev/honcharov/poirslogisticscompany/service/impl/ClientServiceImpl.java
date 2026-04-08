package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.request.create.CreateClientRequest;
import dev.honcharov.poirslogisticscompany.dto.request.search.ClientSearchRequest;
import dev.honcharov.poirslogisticscompany.dto.request.update.UpdateClientRequest;
import dev.honcharov.poirslogisticscompany.dto.response.ClientResponse;
import dev.honcharov.poirslogisticscompany.entity.Client;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;
import dev.honcharov.poirslogisticscompany.exception.AlreadyExistsException;
import dev.honcharov.poirslogisticscompany.exception.CannotDeleteException;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.mapper.ClientMapper;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import dev.honcharov.poirslogisticscompany.repository.specification.ClientSpecificationBuilder;
import dev.honcharov.poirslogisticscompany.service.ClientService;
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

    @Override
    public List<ClientResponse> findAll() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toResponse)
                .toList();
    }

    @Override
    public Page<ClientResponse> findAll(ClientSearchRequest searchRequest, Pageable pageable) {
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
    public ClientResponse update(Long id, UpdateClientRequest dto) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + id));

        client.setFirstName(dto.firstName());
        client.setLastName(dto.lastName());
        client.setPhoneNumber(dto.phoneNumber());

        // перервірка транзакційності
//        if (true) {
//            throw new RuntimeException("Перевірка транзакційності");
//        }

        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + id));

        if (hasActiveShipments(client)) {
            throw new CannotDeleteException("Cannot delete client with active shipments");
        }

        clientRepository.delete(client);
    }

    private boolean hasActiveShipments(Client client) {
        return client.getSentShipments().stream()
                .anyMatch(s -> s.getShipmentStatus() != ShipmentStatus.CLOSED);
    }
}
