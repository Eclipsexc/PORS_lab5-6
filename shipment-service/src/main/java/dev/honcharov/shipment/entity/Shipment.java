package dev.honcharov.shipment.entity;

import dev.honcharov.shipment.entity.enums.ShipmentStatus;
import dev.honcharov.shipment.entity.enums.ShipmentType;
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
@Table(name = "shipments", schema = "SHIPMENT_SCHEMA")
public class Shipment {

    @Id
    @Column(name = "shipment_uuid")
    private UUID shipmentUUID;

    @Column(name = "sent_at", nullable = false, updatable = false)
    private LocalDateTime sentAt;

    @Column(name = "receiver_id", nullable = false)
    private Long receiverId;

    @Column(name = "sender_id", nullable = false)
    private Long senderId;

    @Enumerated(EnumType.STRING)
    @Column(name = "shipment_status", nullable = false)
    private ShipmentStatus shipmentStatus;

    @Column(name = "route_id", nullable = false)
    private Long routeId;

    @Column(name = "current_warehouse_id")
    private Long currentWarehouseId;

    @Column(name = "current_transport_id", length = 20)
    private String currentTransportId;

    @Column(name = "next_warehouse_id")
    private Long nextWarehouseId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ShipmentType type;
}
