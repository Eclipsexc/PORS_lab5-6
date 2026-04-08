package dev.honcharov.poirslogisticscompany.repository;

import dev.honcharov.poirslogisticscompany.entity.Shipment;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, UUID>, JpaSpecificationExecutor<Shipment> {

    long countByCurrentWarehouseIdAndType(Long warehouseId, ShipmentType type); 

    List<Shipment> findByRouteId(Long routeId);

    long countBySentAtAfter(LocalDateTime sentAt);
}
