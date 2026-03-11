package dev.honcharov.poirslogisticscompany.repository;

import dev.honcharov.poirslogisticscompany.entity.Transport;

import java.util.List;
import java.util.Optional;

public interface TransportRepository {

    List<Transport> findAll();

    Optional<Transport> findByRegistrationNUmber(String registrationNumber);

    Transport save(Transport transport);
}
