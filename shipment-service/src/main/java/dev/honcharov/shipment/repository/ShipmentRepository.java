package dev.honcharov.shipment.repository;

import dev.honcharov.shipment.entity.Shipment;
import dev.honcharov.shipment.entity.enums.ShipmentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, UUID>, JpaSpecificationExecutor<Shipment> {
    long countByCurrentWarehouseIdAndType(
            Long currentWarehouseId,
            ShipmentType type
    );

    List<Shipment> findByRouteId(Long routeId);

    long countBySentAtAfter(LocalDateTime dateTime);
}
