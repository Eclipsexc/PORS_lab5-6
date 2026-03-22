package dev.honcharov.poirslogisticscompany.repository.impl;

import dev.honcharov.poirslogisticscompany.entity.Transport;
import dev.honcharov.poirslogisticscompany.repository.TransportRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class TransportRepositoryInMemory implements TransportRepository {

    private List<Transport> database;

    public TransportRepositoryInMemory() {
        database = new CopyOnWriteArrayList<>();
    }

    @Override
    public List<Transport> findAll() {
        return database;
    }

    @Override
    public Optional<Transport> findByRegistrationNumber(String registrationNumber) {
        return database.stream()
                .filter(t -> t.getRegistrationNumber().equals(registrationNumber))
                .findFirst();
    }

    @Override
    public Transport save(Transport transport) {
        database.add(transport);
        return transport;
    }
}
