package com.agroflow.irrigation.platform.u201621873.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Immutable, non-negative water volume. The amount is normalized to two decimals,
 * so equality does not depend on the decimal scale received.
 *
 * @param amount amount representable in DECIMAL(15,2)
 * @param unit   volume unit
 * @author Student Full Name
 */
public record WaterVolume(BigDecimal amount, VolumeUnit unit) {

    private static final int DECIMALS = 2;
    private static final int MAX_INTEGER_DIGITS = 13;

    public WaterVolume {
        if (amount == null) throw new IllegalArgumentException("validation.volume.amount.required");
        if (unit == null) throw new IllegalArgumentException("validation.volume.unit.invalid");
        if (amount.signum() < 0) throw new IllegalArgumentException("validation.volume.amount.negative");
        var significant = amount.stripTrailingZeros();
        if (significant.scale() > DECIMALS || (long) significant.precision() - significant.scale() > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("validation.volume.amount.precision");
        }
        amount = amount.setScale(DECIMALS, RoundingMode.UNNECESSARY);
    }

    /** @return true when the amount is strictly greater than zero */
    public boolean isPositive() {
        return amount.signum() > 0;
    }

    /**
     * @param other volume to compare
     * @return true when both volumes use the same unit
     */
    public boolean hasSameUnit(WaterVolume other) {
        return unit == other.unit;
    }

    /**
     * @param other volume to compare, in the same unit
     * @return true when this amount is greater than the other one
     */
    public boolean exceeds(WaterVolume other) {
        return amount.compareTo(other.amount) > 0;
    }

    /**
     * @param other volume to subtract
     * @return a new volume holding the difference
     * @throws IllegalArgumentException when units differ or the result would be negative
     */
    public WaterVolume subtract(WaterVolume other) {
        if (!hasSameUnit(other)) throw new IllegalArgumentException("validation.volume.unit.mismatch");
        return new WaterVolume(amount.subtract(other.amount), unit);
    }
}
