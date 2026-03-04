package dev.honcharov.poirslogisticscompany.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Address {

    private OperatedCountries country;

    private String region;

    private String city;

    private String street;

    private String houseNumber;
}
