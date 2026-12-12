package com.coldchain.storage.platform.u201621873.storage.domain.model.events;

import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;

/**
 * Domain event raised when a storage booking is registered.
 *
 * @param roomId            booked cold room
 * @param bookingId         generated booking identifier
 * @param requestedCapacity capacity to commit
 * @param requestedAt       request date and time
 * @author Student Full Name
 */
public record StorageBookingCreatedEvent(Long roomId, Long bookingId, StorageCapacity requestedCapacity,
                                         LocalDateTime requestedAt) {
}
