package com.coldchain.storage.platform.u201621873.storage.domain.repositories;

import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.StorageBooking;

/**
 * Domain port for storage booking persistence.
 *
 * @author Student Full Name
 */
public interface StorageBookingRepository {

    StorageBooking save(StorageBooking storageBooking);
}
