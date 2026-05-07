package dev.honcharov.warehouse.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.io.Serializable;

@Getter
@AllArgsConstructor
public enum ShipmentType implements Serializable {
    LIGHT(1000, 350, 250, 20),
    SMALL(5000, 400, 300, 200),
    MEDIUM(30000, 700, 500, 400),
    LARGE(100000, 1200, 800, 800),
    PALLET(1000000, 1200, 800, 1700);

    private final int maxWeightGrams;
    private final int maxLengthMm;
    private final int maxWidthMm;
    private final int maxHeightMm;
}
