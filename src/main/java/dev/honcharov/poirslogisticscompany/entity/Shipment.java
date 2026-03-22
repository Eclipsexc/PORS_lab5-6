package dev.honcharov.poirslogisticscompany.entity;

import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentStatus;
import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Builder
public class Shipment {

    private UUID shipmentUUID;

    private Client receiver;

    private Client sender;

    private ShipmentStatus shipmentStatus;

    private Route route;

    private Warehouse currentWarehouse;

    private Transport currentTransport;

    private Warehouse nextWarehouse;

    private ShipmentType type;
}
