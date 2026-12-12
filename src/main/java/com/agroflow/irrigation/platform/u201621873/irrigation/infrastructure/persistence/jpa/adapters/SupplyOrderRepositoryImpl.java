package com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u201621873.shared.infrastructure.events.DomainEventPublisher;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.assemblers.SupplyOrderPersistenceAssembler;
import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.repositories.SupplyOrderPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Adapter of the order port; publishes the creation event once the id exists.
 *
 * @author Student Full Name
 */
@Repository
@RequiredArgsConstructor
public class SupplyOrderRepositoryImpl implements SupplyOrderRepository {

    private final SupplyOrderPersistenceRepository supplyOrderPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    @Override
    public SupplyOrder save(SupplyOrder supplyOrder) {
        boolean isNew = supplyOrder.getId() == null;
        var entity = supplyOrderPersistenceRepository.save(
                SupplyOrderPersistenceAssembler.toPersistenceFromDomain(supplyOrder));
        var saved = SupplyOrderPersistenceAssembler.toDomainFromPersistence(entity);
        if (isNew) {
            saved.onCreated();
            domainEventPublisher.publishAndClearEvents(saved);
        }
        return saved;
    }
}
