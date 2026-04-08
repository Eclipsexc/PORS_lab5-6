package dev.honcharov.poirslogisticscompany.entity;

import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    @Column(name = "shipment_uuid")
    private UUID shipmentUUID;

    @Column(name = "sent_at", nullable = false, updatable = false)
    private LocalDateTime sentAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_id", nullable = false)
    private Client receiver;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id", nullable = false)
    private Client sender;

    @Enumerated(EnumType.STRING)
    @Column(name = "shipment_status", nullable = false)
    private ShipmentStatus shipmentStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_warehouse_id")
    private Warehouse currentWarehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_transport_id")
    private Transport currentTransport;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "next_warehouse_id")
    private Warehouse nextWarehouse;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ShipmentType type;
}
