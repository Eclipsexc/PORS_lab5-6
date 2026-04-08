package dev.honcharov.poirslogisticscompany.entity;

import dev.honcharov.poirslogisticscompany.entity.enums.OperatedCities;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "roads")
public class Road {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "city_to", nullable = false)
    private OperatedCities to;

    @Enumerated(EnumType.STRING)
    @Column(name = "city_from", nullable = false)
    private OperatedCities from;

    @Column(name = "distance_in_kilometers", nullable = false)
    private double distanceInKilometers;
}
