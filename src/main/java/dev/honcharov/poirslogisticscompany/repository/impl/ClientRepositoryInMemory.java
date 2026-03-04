package dev.honcharov.poirslogisticscompany.repository.impl;

import dev.honcharov.poirslogisticscompany.model.Client;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class ClientRepositoryInMemory implements ClientRepository {

    private List<Client> database;

    public ClientRepositoryInMemory() {
        database = new ArrayList<>();
    }

    @Override
    public List<Client> findAll() {
        return database;
    }

    @Override
    public Optional<Client> findById(Long id) {
        return database.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<Client> findByEmail(String email) {
        return database.stream()
                .filter(c -> c.getEmail().equals(email))
                .findFirst();
    }

    @Override
    public Client save(Client client) {
        database.add(client);
        return client;
    }

    @Override
    public void deleteById(Long id) {
        Client client = database.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .get();

        database.remove(client);
    }

    @Override
    public boolean existsById(Long id) {
        return database.stream()
                .anyMatch(c -> c.getId().equals(id));
    }
}
