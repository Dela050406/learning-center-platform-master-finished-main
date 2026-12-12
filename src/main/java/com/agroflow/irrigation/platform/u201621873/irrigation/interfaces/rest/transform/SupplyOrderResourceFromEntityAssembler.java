package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform.WaterVolumeResourceAssembler;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.SupplyOrderResource;

/**
 * Builds the order response.
 *
 * @author Student Full Name
 */
public final class SupplyOrderResourceFromEntityAssembler {

    private SupplyOrderResourceFromEntityAssembler() {
    }

    public static SupplyOrderResource toResourceFromEntity(SupplyOrder order) {
        return new SupplyOrderResource(order.getId(), order.getStationId(), order.getFarmCode(),
                WaterVolumeResourceAssembler.toResourceFromValueObject(order.getRequestedVolume()),
                order.getRequestedAt().format(DateTimeFormats.DATE_TIME),
                order.getOrderStatus().name());
    }
}
