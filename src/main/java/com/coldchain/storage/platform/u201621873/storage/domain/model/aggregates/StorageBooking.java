package com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u201621873.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u201621873.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u201621873.storage.domain.model.valueobjects.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

/**
 * Reservation of storage capacity in a cold room.
 *
 * @author Student Full Name
 */
@Getter
@AllArgsConstructor
public class StorageBooking extends AbstractDomainAggregateRoot<StorageBooking> {

    private static final ZoneId BUSINESS_ZONE = ZoneId.of("America/Lima");
    private static final Pattern CUSTOMER_CODE_PATTERN = Pattern.compile("[A-Z]{3}\\d{3}");

    private final Long id;
    private final Long roomId;
    private final String customerCode;
    private final StorageCapacity requestedCapacity;
    private final BookingStatus bookingStatus;
    private final LocalDateTime requestedAt;

    /** Creates a new PENDING booking, enforcing its invariants. */
    public StorageBooking(Long roomId, String customerCode, StorageCapacity requestedCapacity,
                          LocalDateTime requestedAt) {
        if (roomId == null || roomId <= 0) {
            throw new IllegalArgumentException("validation.room-id.positive");
        }
        if (customerCode == null || !CUSTOMER_CODE_PATTERN.matcher(customerCode).matches()) {
            throw new IllegalArgumentException("validation.customer-code.format");
        }
        if (requestedCapacity == null || !requestedCapacity.isPositive()) {
            throw new IllegalArgumentException("validation.capacity.amount.positive");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(BUSINESS_ZONE))) {
            throw new IllegalArgumentException("validation.requested-at.future");
        }
        this.id = null;
        this.roomId = roomId;
        this.customerCode = customerCode;
        this.requestedCapacity = requestedCapacity;
        this.bookingStatus = BookingStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    /** Registers the creation event. Must be called once the identifier exists. */
    public void onCreated() {
        registerDomainEvent(new StorageBookingCreatedEvent(roomId, id, requestedCapacity, requestedAt));
    }
}
