package com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u201621873.shared.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumePersistenceEmbeddable;

/**
 * Maps water volumes between domain and persistence.
 *
 * @author Student Full Name
 */
public final class WaterVolumePersistenceAssembler {

    private WaterVolumePersistenceAssembler() {
    }

    public static WaterVolume toDomainFromPersistence(WaterVolumePersistenceEmbeddable embeddable) {
        return new WaterVolume(embeddable.getAmount(), embeddable.getUnit());
    }

    public static WaterVolumePersistenceEmbeddable toPersistenceFromDomain(WaterVolume volume) {
        return new WaterVolumePersistenceEmbeddable(volume.amount(), volume.unit());
    }
}
