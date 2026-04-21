package dev.honcharov.tracking.repository;

import dev.honcharov.tracking.entity.Transport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface TransportRepository extends JpaRepository<Transport, String>, JpaSpecificationExecutor<Transport> {
}
