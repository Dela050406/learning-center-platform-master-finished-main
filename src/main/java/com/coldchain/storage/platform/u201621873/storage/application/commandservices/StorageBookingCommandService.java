package com.coldchain.storage.platform.u201621873.storage.application.commandservices;

import com.coldchain.storage.platform.u201621873.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u201621873.shared.application.result.Result;
import com.coldchain.storage.platform.u201621873.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.StorageBooking;

/**
 * Write operations on storage bookings.
 *
 * @author Student Full Name
 */
public interface StorageBookingCommandService {

    /**
     * @param command booking data
     * @return the registered booking, or the reason it was rejected
     */
    Result<StorageBooking, ApplicationError> handle(CreateStorageBookingCommand command);
}
