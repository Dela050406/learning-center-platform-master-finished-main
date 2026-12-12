package com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform.StorageCapacityResourceAssembler;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.StorageBookingResource;

/**
 * Builds the booking response.
 *
 * @author Student Full Name
 */
public final class StorageBookingResourceFromEntityAssembler {

    private StorageBookingResourceFromEntityAssembler() {
    }

    public static StorageBookingResource toResourceFromEntity(StorageBooking booking) {
        return new StorageBookingResource(booking.getId(), booking.getRoomId(), booking.getCustomerCode(),
                StorageCapacityResourceAssembler.toResourceFromValueObject(booking.getRequestedCapacity()),
                booking.getRequestedAt().format(DateTimeFormats.DATE_TIME),
                booking.getBookingStatus().name());
    }
}
