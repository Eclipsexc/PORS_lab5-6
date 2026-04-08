package dev.honcharov.poirslogisticscompany.entity;

import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "warehouses")
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OperatedCities city;

    @ElementCollection
    @CollectionTable(name = "warehouse_capacity", joinColumns = @JoinColumn(name = "warehouse_id"))
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "shipment_type")
    @Column(name = "capacity")
    private Map<ShipmentType, Integer> capacity;

    @OneToMany(mappedBy = "currentWarehouse", fetch = FetchType.LAZY)
    private List<Shipment> currentShipments;
}
