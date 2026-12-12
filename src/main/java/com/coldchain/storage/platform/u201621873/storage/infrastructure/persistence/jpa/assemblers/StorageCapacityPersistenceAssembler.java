package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.embeddables.StorageCapacityPersistenceEmbeddable;

/**
 * Maps storage capacities between domain and persistence.
 *
 * @author Student Full Name
 */
public final class StorageCapacityPersistenceAssembler {

    private StorageCapacityPersistenceAssembler() {
    }

    public static StorageCapacity toDomainFromPersistence(StorageCapacityPersistenceEmbeddable embeddable) {
        return new StorageCapacity(embeddable.getAmount(), embeddable.getUnit());
    }

    public static StorageCapacityPersistenceEmbeddable toPersistenceFromDomain(StorageCapacity capacity) {
        return new StorageCapacityPersistenceEmbeddable(capacity.amount(), capacity.unit());
    }
}
