package com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform.StorageCapacityResourceAssembler;
import com.coldchain.storage.platform.u201621873.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.CreateStorageBookingResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

/**
 * Builds the booking command from the request.
 *
 * @author Student Full Name
 */
public final class CreateStorageBookingCommandFromResourceAssembler {

    private CreateStorageBookingCommandFromResourceAssembler() {
    }

    public static CreateStorageBookingCommand toCommandFromResource(CreateStorageBookingResource resource) {
        return new CreateStorageBookingCommand(resource.roomId(), resource.customerCode(),
                StorageCapacityResourceAssembler.toValueObjectFromResource(resource.requestedCapacity()),
                parse(resource.requestedAt()));
    }

    private static LocalDateTime parse(String value) {
        try {
            return LocalDateTime.parse(value, DateTimeFormats.DATE_TIME);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("validation.requested-at.format");
        }
    }
}
