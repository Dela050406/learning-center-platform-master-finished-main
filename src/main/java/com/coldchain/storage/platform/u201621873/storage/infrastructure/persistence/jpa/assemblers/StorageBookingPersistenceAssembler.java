package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.assemblers.StorageCapacityPersistenceAssembler;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.entities.StorageBookingPersistenceEntity;

/**
 * Maps storage bookings between domain and persistence.
 *
 * @author Student Full Name
 */
public final class StorageBookingPersistenceAssembler {

    private StorageBookingPersistenceAssembler() {
    }

    public static StorageBooking toDomainFromPersistence(StorageBookingPersistenceEntity entity) {
        return new StorageBooking(entity.getId(), entity.getRoomId(), entity.getCustomerCode(),
                StorageCapacityPersistenceAssembler.toDomainFromPersistence(entity.getRequestedCapacity()),
                entity.getBookingStatus(), entity.getRequestedAt());
    }

    public static StorageBookingPersistenceEntity toPersistenceFromDomain(StorageBooking booking) {
        var entity = new StorageBookingPersistenceEntity();
        entity.setId(booking.getId());
        entity.setRoomId(booking.getRoomId());
        entity.setCustomerCode(booking.getCustomerCode());
        entity.setRequestedCapacity(
                StorageCapacityPersistenceAssembler.toPersistenceFromDomain(booking.getRequestedCapacity()));
        entity.setBookingStatus(booking.getBookingStatus());
        entity.setRequestedAt(booking.getRequestedAt());
        return entity;
    }
}
