package com.coldchain.storage.platform.u201621873.storage.application.commands;

import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;

/**
 * Intent to register a storage booking.
 *
 * @author Student Full Name
 */
public record CreateStorageBookingCommand(Long roomId, String customerCode, StorageCapacity requestedCapacity,
                                          LocalDateTime requestedAt) {
}
