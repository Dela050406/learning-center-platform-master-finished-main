package com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.CapacityUnit;
import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.StorageCapacityResource;

/**
 * Maps storage capacities between the API and the domain.
 *
 * @author Student Full Name
 */
public final class StorageCapacityResourceAssembler {

    private StorageCapacityResourceAssembler() {
    }

    public static StorageCapacity toValueObjectFromResource(StorageCapacityResource resource) {
        return new StorageCapacity(resource.amount(), CapacityUnit.valueOf(resource.unit()));
    }

    public static StorageCapacityResource toResourceFromValueObject(StorageCapacity capacity) {
        return new StorageCapacityResource(capacity.amount(), capacity.unit().name());
    }
}
