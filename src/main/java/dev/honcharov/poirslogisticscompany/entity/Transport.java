package dev.honcharov.poirslogisticscompany.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class Transport {

    private String registrationNumber;

    private Warehouse currentWarehouse;

    private List<Shipment> currentlyTransportedShipments;

    private double overallLoadCapacityInKg;
}
