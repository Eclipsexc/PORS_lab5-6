package dev.honcharov.poirslogisticscompany.repository.impl;

import dev.honcharov.poirslogisticscompany.entity.Client;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class ClientRepositoryInMemory implements ClientRepository {

    private List<Client> database;
    private AtomicLong idSequence;

    public ClientRepositoryInMemory() {
        database = new CopyOnWriteArrayList<>();
        idSequence = new AtomicLong(1);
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
        client.setId(idSequence.getAndIncrement());
        database.add(client);
        return client;
    }
}
