package com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Immutable, non-negative storage capacity. The amount is normalized to two decimals,
 * so equality does not depend on the decimal scale received.
 *
 * @param amount amount representable in DECIMAL(15,2)
 * @param unit   mass unit
 * @author Student Full Name
 */
public record StorageCapacity(BigDecimal amount, CapacityUnit unit) {

    private static final int DECIMALS = 2;
    private static final int MAX_INTEGER_DIGITS = 13;

    public StorageCapacity {
        if (amount == null) throw new IllegalArgumentException("validation.capacity.amount.required");
        if (unit == null) throw new IllegalArgumentException("validation.capacity.unit.invalid");
        if (amount.signum() < 0) throw new IllegalArgumentException("validation.capacity.amount.negative");
        var significant = amount.stripTrailingZeros();
        if (significant.scale() > DECIMALS || (long) significant.precision() - significant.scale() > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("validation.capacity.amount.precision");
        }
        amount = amount.setScale(DECIMALS, RoundingMode.UNNECESSARY);
    }

    /** @return true when the amount is strictly greater than zero */
    public boolean isPositive() {
        return amount.signum() > 0;
    }

    /**
     * @param other capacity to compare
     * @return true when both capacities use the same unit
     */
    public boolean hasSameUnit(StorageCapacity other) {
        return unit == other.unit;
    }

    /**
     * @param other capacity to compare, in the same unit
     * @return true when this amount is greater than the other one
     */
    public boolean exceeds(StorageCapacity other) {
        return amount.compareTo(other.amount) > 0;
    }

    /**
     * @param other capacity to subtract
     * @return a new capacity holding the difference
     * @throws IllegalArgumentException when units differ or the result would be negative
     */
    public StorageCapacity subtract(StorageCapacity other) {
        if (!hasSameUnit(other)) throw new IllegalArgumentException("validation.capacity.unit.mismatch");
        return new StorageCapacity(amount.subtract(other.amount), unit);
    }
}
