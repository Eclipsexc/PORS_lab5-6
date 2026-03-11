package dev.honcharov.poirslogisticscompany.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class Client {

    private Long id;

    private String email;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private List<Shipment> receivedShipments;

    private List<Shipment> sentShipments;
}
