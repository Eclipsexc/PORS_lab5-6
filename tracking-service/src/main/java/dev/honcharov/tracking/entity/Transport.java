package dev.honcharov.tracking.entity;

import dev.honcharov.tracking.entity.enums.ShipmentType;
import jakarta.persistence.*;
import lombok.*;

import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transports", schema = "TRACKING_SCHEMA")
public class Transport {

    @Id
    @Column(name = "registration_number", length = 20)
    private String registrationNumber;

    @Column(name = "current_warehouse_id")
    private Long currentWarehouseId;

    @ElementCollection
    @CollectionTable(name = "transport_load_capacity", schema = "TRACKING_SCHEMA", joinColumns = @JoinColumn(name = "registration_number"))
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "shipment_type")
    @Column(name = "capacity")
    private Map<ShipmentType, Integer> loadCapacity;
}
