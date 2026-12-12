package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository of cold rooms.
 *
 * @author Student Full Name
 */
public interface ColdRoomPersistenceRepository extends JpaRepository<ColdRoomPersistenceEntity, Long> {
}
