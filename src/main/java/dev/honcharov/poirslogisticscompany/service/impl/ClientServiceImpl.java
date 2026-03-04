package dev.honcharov.poirslogisticscompany.service.impl;

import dev.honcharov.poirslogisticscompany.dto.ClientDto;
import dev.honcharov.poirslogisticscompany.exception.NotFoundException;
import dev.honcharov.poirslogisticscompany.model.Client;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import dev.honcharov.poirslogisticscompany.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client findById(
            Long id
    ) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client not found with id: " + id));
    }

    @Override
    public Client findByEmail(
            String email
    ) {
        return clientRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Client not found with email: " + email));
    }

    @Override
    public Client create(
            ClientDto dto
    ) {
        Client client = Client.builder()
                .email(dto.email())
                .firstName(dto.firstName())
                .lastName(dto.lastName())
                .phoneNumber(dto.phoneNumber())
                .build();
        return clientRepository.save(client);
    }

    @Override
    public Client update(
            Long id,
            ClientDto dto
    ) {
        Client existing = findById(id);
        existing.setEmail(dto.email());
        existing.setFirstName(dto.firstName());
        existing.setLastName(dto.lastName());
        existing.setPhoneNumber(dto.phoneNumber());
        return clientRepository.save(existing);
    }

    @Override
    public void delete(
            Long id
    ) {
        if (!clientRepository.existsById(id)) {
            throw new NotFoundException("Client not found with id: " + id);
        }
        clientRepository.deleteById(id);
    }
}
