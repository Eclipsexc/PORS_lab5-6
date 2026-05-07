package dev.honcharov.warehouse.entity;

import dev.honcharov.warehouse.entity.enums.OperatedCities;
import dev.honcharov.warehouse.entity.enums.ShipmentType;
import jakarta.persistence.*;
import lombok.*;

import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "warehouses", schema = "WAREHOUSE_SCHEMA")
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OperatedCities city;

    @ElementCollection
    @CollectionTable(name = "warehouse_capacity", schema = "WAREHOUSE_SCHEMA", joinColumns = @JoinColumn(name = "warehouse_id"))
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "shipment_type")
    @Column(name = "capacity")
    private Map<ShipmentType, Integer> capacity;
}
