package com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.assemblers.WaterVolumePersistenceAssembler;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;

/**
 * Maps water stations between domain and persistence.
 *
 * @author Student Full Name
 */
public final class WaterStationPersistenceAssembler {

    private WaterStationPersistenceAssembler() {
    }

    public static WaterStation toDomainFromPersistence(WaterStationPersistenceEntity entity) {
        return new WaterStation(entity.getId(), entity.getStationCode(), entity.getLocationCode(),
                WaterVolumePersistenceAssembler.toDomainFromPersistence(entity.getAvailableVolume()),
                entity.getActiveOrderId(), entity.getVersion());
    }

    public static WaterStationPersistenceEntity toPersistenceFromDomain(WaterStation waterStation) {
        var entity = new WaterStationPersistenceEntity();
        entity.setId(waterStation.getId());
        entity.setStationCode(waterStation.getStationCode());
        entity.setLocationCode(waterStation.getLocationCode());
        entity.setAvailableVolume(
                WaterVolumePersistenceAssembler.toPersistenceFromDomain(waterStation.getAvailableVolume()));
        entity.setActiveOrderId(waterStation.getActiveOrderId());
        entity.setVersion(waterStation.getVersion());
        return entity;
    }
}
