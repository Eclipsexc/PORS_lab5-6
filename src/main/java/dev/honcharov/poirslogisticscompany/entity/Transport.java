package dev.honcharov.poirslogisticscompany.entity;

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
