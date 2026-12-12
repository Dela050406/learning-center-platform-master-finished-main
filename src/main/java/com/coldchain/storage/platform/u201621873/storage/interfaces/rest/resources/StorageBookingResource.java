package com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.StorageCapacityResource;

/**
 * Booking as exposed by the API.
 *
 * @author Student Full Name
 */
public record StorageBookingResource(Long id, Long roomId, String customerCode,
                                     StorageCapacityResource requestedCapacity, String requestedAt,
                                     String bookingStatus) {
}
