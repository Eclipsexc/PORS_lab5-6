package dev.honcharov.poirslogisticscompany.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Transport {

    private String registrationNumber;

    private Warehouse currentWarehouse;

    private Shipment currentShipment;
}
