package com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository of supply orders.
 *
 * @author Student Full Name
 */
public interface SupplyOrderPersistenceRepository extends JpaRepository<SupplyOrderPersistenceEntity, Long> {
}
