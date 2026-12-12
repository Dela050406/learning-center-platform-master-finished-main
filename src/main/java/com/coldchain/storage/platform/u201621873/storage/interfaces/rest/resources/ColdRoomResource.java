package com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.StorageCapacityResource;

/**
 * Cold room as exposed by the API.
 *
 * @author Student Full Name
 */
public record ColdRoomResource(Long id, String roomCode, String locationCode,
                               StorageCapacityResource availableCapacity, Long activeBookingId, String roomStatus) {
}
