package dev.honcharov.poirslogisticscompany.repository.impl;

import dev.honcharov.poirslogisticscompany.entity.Transport;
import dev.honcharov.poirslogisticscompany.repository.TransportRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class TransportRepositoryInMemory implements TransportRepository {

    private List<Transport> database;

    public TransportRepositoryInMemory() {
        database = new CopyOnWriteArrayList<>();

        initDatabase();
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

    private void initDatabase() {
        save(Transport.builder()
                .registrationNumber("АА1234ВВ")
                .overallLoadCapacityInKg(700)
                .currentlyTransportedShipments(new ArrayList<>()).build());
        save(Transport.builder()
                .registrationNumber("ВС5678КМ")
                .overallLoadCapacityInKg(1000)
                .currentlyTransportedShipments(new ArrayList<>()).build());
        save(Transport.builder()
                .registrationNumber("КА9012НО")
                .overallLoadCapacityInKg(3000)
                .currentlyTransportedShipments(new ArrayList<>()).build());
        save(Transport.builder()
                .registrationNumber("ОР3456ТУ")
                .overallLoadCapacityInKg(8000)
                .currentlyTransportedShipments(new ArrayList<>()).build());
        save(Transport.builder()
                .registrationNumber("HM7890FX")
                .overallLoadCapacityInKg(20000)
                .currentlyTransportedShipments(new ArrayList<>()).build());
    }
}
