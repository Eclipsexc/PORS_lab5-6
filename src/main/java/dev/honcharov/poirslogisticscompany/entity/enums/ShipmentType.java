package dev.honcharov.poirslogisticscompany.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ShipmentType {
    LIGHT(1000, 350, 250, 20),
    SMALL(5000, 400, 300, 200),
    MEDIUM(30000, 700, 500, 400),
    LARGE(100000, 1200, 800, 800),
    PALLET(1000000, 1200, 800, 1700);

    private final int maxWeightGrams;
    private final int maxLengthMm;
    private final int maxWidthMm;
    private final int maxHeightMm;

    /**
     * Обчислює об'єм посилки в см³
     */
    public double getVolumeMm3() {
        return (long) maxLengthMm * maxWidthMm * maxHeightMm;
    }

    /**
     * Показує, скільки посилок поточного типу (this) вміщується в одну посилку іншого типу (target)
     * Наприклад: MEDIUM.calculateEquivalency(LARGE)
     */
    public double calculateEquivalency(ShipmentType target) {
        if (this.getVolumeMm3() == 0) return 0;
        return target.getVolumeMm3() / this.getVolumeMm3();
    }

    /**
     * Статичний метод для зручного порівняння двох будь-яких типів
     */
    public static double getRatio(ShipmentType source, ShipmentType target) {
        return source.calculateEquivalency(target);
    }
}
