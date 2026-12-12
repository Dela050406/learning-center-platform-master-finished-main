package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.embeddables.StorageCapacityPersistenceEmbeddable;
import com.coldchain.storage.platform.u201621873.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.platform.u201621873.storage.domain.model.valueobjects.BookingStatus;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Persistence entity of a storage booking.
 *
 * @author Student Full Name
 */
@Entity
@Table(name = "storage_booking")
@Getter
@Setter
public class StorageBookingPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long roomId;

    @Column(length = 6, nullable = false)
    private String customerCode;

    @Embedded
    @AttributeOverride(name = "amount", column = @Column(name = "requested_capacity_amount", precision = 15, scale = 2, nullable = false))
    @AttributeOverride(name = "unit", column = @Column(name = "requested_capacity_unit", length = 3, nullable = false))
    private StorageCapacityPersistenceEmbeddable requestedCapacity;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private BookingStatus bookingStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
