package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.entities.StorageBookingPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository of storage bookings.
 *
 * @author Student Full Name
 */
public interface StorageBookingPersistenceRepository extends JpaRepository<StorageBookingPersistenceEntity, Long> {
}
