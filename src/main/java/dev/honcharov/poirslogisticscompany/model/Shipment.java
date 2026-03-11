package dev.honcharov.poirslogisticscompany.model;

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

    private Status status;

    private Route route;

    private Warehouse currentWarehouse;

    private Transport currentTransport;

    private Warehouse nextWarehouse;
}
