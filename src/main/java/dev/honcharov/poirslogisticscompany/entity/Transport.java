package dev.honcharov.poirslogisticscompany.entity;

import dev.honcharov.poirslogisticscompany.entity.enums.ShipmentType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@Builder
public class Transport {

    private String registrationNumber;

    private Warehouse currentWarehouse;

    private List<Shipment> currentlyTransportedShipments;

    private Map<ShipmentType, Integer> loadCapacity;
}
