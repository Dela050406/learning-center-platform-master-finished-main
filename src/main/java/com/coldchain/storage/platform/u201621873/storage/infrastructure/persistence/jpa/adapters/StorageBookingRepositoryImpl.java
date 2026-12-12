package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u201621873.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u201621873.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.assemblers.StorageBookingPersistenceAssembler;
import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.repositories.StorageBookingPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Adapter of the booking port; publishes the creation event once the id exists.
 *
 * @author Student Full Name
 */
@Repository
@RequiredArgsConstructor
public class StorageBookingRepositoryImpl implements StorageBookingRepository {

    private final StorageBookingPersistenceRepository storageBookingPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    @Override
    public StorageBooking save(StorageBooking storageBooking) {
        boolean isNew = storageBooking.getId() == null;
        var entity = storageBookingPersistenceRepository.save(
                StorageBookingPersistenceAssembler.toPersistenceFromDomain(storageBooking));
        var saved = StorageBookingPersistenceAssembler.toDomainFromPersistence(entity);
        if (isNew) {
            saved.onCreated();
            domainEventPublisher.publishAndClearEvents(saved);
        }
        return saved;
    }
}
