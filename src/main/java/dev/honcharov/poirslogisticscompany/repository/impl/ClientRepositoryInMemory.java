package dev.honcharov.poirslogisticscompany.repository.impl;

import dev.honcharov.poirslogisticscompany.entity.Client;
import dev.honcharov.poirslogisticscompany.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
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

        initDatabase();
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

    private void initDatabase() {
        save(Client.builder()
                .email("ivan.petrenko@gmail.com")
                .firstName("Іван")
                .lastName("Петренко")
                .phoneNumber("+380501234567")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        save(Client.builder()
                .email("olena.kovalenko@ukr.net")
                .firstName("Олена")
                .lastName("Коваленко")
                .phoneNumber("+380672345678")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        save(Client.builder()
                .email("mykola.savchenko@gmail.com")
                .firstName("Микола")
                .lastName("Савченко")
                .phoneNumber("+380933456789")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        save(Client.builder()
                .email("tetiana.bondarenko@yahoo.com")
                .firstName("Тетяна")
                .lastName("Бондаренко")
                .phoneNumber("+380504567890")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());

        save(Client.builder()
                .email("andriy.shevchenko@meta.ua")
                .firstName("Андрій")
                .lastName("Шевченко")
                .phoneNumber("+380675678901")
                .receivedShipments(new ArrayList<>())
                .sentShipments(new ArrayList<>())
                .build());
    }
}
