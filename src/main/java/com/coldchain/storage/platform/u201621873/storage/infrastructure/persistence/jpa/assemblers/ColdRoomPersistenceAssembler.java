package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.assemblers.StorageCapacityPersistenceAssembler;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;

/**
 * Maps cold rooms between domain and persistence.
 *
 * @author Student Full Name
 */
public final class ColdRoomPersistenceAssembler {

    private ColdRoomPersistenceAssembler() {
    }

    public static ColdRoom toDomainFromPersistence(ColdRoomPersistenceEntity entity) {
        return new ColdRoom(entity.getId(), entity.getRoomCode(), entity.getLocationCode(),
                StorageCapacityPersistenceAssembler.toDomainFromPersistence(entity.getAvailableCapacity()),
                entity.getActiveBookingId(), entity.getVersion());
    }

    public static ColdRoomPersistenceEntity toPersistenceFromDomain(ColdRoom coldRoom) {
        var entity = new ColdRoomPersistenceEntity();
        entity.setId(coldRoom.getId());
        entity.setRoomCode(coldRoom.getRoomCode());
        entity.setLocationCode(coldRoom.getLocationCode());
        entity.setAvailableCapacity(
                StorageCapacityPersistenceAssembler.toPersistenceFromDomain(coldRoom.getAvailableCapacity()));
        entity.setActiveBookingId(coldRoom.getActiveBookingId());
        entity.setVersion(coldRoom.getVersion());
        return entity;
    }
}
