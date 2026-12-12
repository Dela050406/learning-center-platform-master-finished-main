package com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository of water stations.
 *
 * @author Student Full Name
 */
public interface WaterStationPersistenceRepository extends JpaRepository<WaterStationPersistenceEntity, Long> {
}
