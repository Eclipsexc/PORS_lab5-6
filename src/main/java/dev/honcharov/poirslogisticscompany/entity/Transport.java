package dev.honcharov.poirslogisticscompany.entity;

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
@Table(name = "transports")
public class Transport {

    @Id
    @Column(name = "registration_number", length = 20)
    private String registrationNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_warehouse_id")
    private Warehouse currentWarehouse;

    @OneToMany(mappedBy = "currentTransport", fetch = FetchType.LAZY)
    private List<Shipment> currentlyTransportedShipments;

    @ElementCollection
    @CollectionTable(name = "transport_load_capacity", joinColumns = @JoinColumn(name = "registration_number"))
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "shipment_type")
    @Column(name = "capacity")
    private Map<ShipmentType, Integer> loadCapacity;
}
