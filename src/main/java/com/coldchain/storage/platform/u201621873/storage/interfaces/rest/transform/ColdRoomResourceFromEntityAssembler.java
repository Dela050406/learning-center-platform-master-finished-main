package com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform.StorageCapacityResourceAssembler;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.ColdRoomResource;

/**
 * Builds the cold room response.
 *
 * @author Student Full Name
 */
public final class ColdRoomResourceFromEntityAssembler {

    private ColdRoomResourceFromEntityAssembler() {
    }

    public static ColdRoomResource toResourceFromEntity(ColdRoom coldRoom) {
        return new ColdRoomResource(coldRoom.getId(), coldRoom.getRoomCode(), coldRoom.getLocationCode(),
                StorageCapacityResourceAssembler.toResourceFromValueObject(coldRoom.getAvailableCapacity()),
                coldRoom.getActiveBookingId(), coldRoom.getRoomStatus().name());
    }
}
