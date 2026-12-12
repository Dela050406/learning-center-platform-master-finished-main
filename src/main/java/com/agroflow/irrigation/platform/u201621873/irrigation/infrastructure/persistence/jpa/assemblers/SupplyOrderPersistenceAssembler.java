package com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.assemblers.WaterVolumePersistenceAssembler;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;

/**
 * Maps supply orders between domain and persistence.
 *
 * @author Student Full Name
 */
public final class SupplyOrderPersistenceAssembler {

    private SupplyOrderPersistenceAssembler() {
    }

    public static SupplyOrder toDomainFromPersistence(SupplyOrderPersistenceEntity entity) {
        return new SupplyOrder(entity.getId(), entity.getStationId(), entity.getFarmCode(),
                WaterVolumePersistenceAssembler.toDomainFromPersistence(entity.getRequestedVolume()),
                entity.getOrderStatus(), entity.getRequestedAt());
    }

    public static SupplyOrderPersistenceEntity toPersistenceFromDomain(SupplyOrder order) {
        var entity = new SupplyOrderPersistenceEntity();
        entity.setId(order.getId());
        entity.setStationId(order.getStationId());
        entity.setFarmCode(order.getFarmCode());
        entity.setRequestedVolume(
                WaterVolumePersistenceAssembler.toPersistenceFromDomain(order.getRequestedVolume()));
        entity.setOrderStatus(order.getOrderStatus());
        entity.setRequestedAt(order.getRequestedAt());
        return entity;
    }
}
