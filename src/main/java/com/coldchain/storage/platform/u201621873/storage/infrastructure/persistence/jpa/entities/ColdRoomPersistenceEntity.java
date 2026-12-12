package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.embeddables.StorageCapacityPersistenceEmbeddable;
import com.coldchain.storage.platform.u201621873.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

/**
 * Persistence entity of a cold room.
 *
 * @author Student Full Name
 */
@Entity
@Table(name = "cold_room")
@Getter
@Setter
public class ColdRoomPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(length = 9, nullable = false, unique = true)
    private String roomCode;

    @Column(nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverride(name = "amount", column = @Column(name = "available_capacity_amount", precision = 15, scale = 2, nullable = false))
    @AttributeOverride(name = "unit", column = @Column(name = "available_capacity_unit", length = 3, nullable = false))
    private StorageCapacityPersistenceEmbeddable availableCapacity;

    private Long activeBookingId;

    @Version
    private Long version;
}
