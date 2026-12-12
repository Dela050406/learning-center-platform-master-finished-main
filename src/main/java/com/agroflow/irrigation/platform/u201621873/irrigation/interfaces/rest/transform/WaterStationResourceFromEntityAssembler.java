package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform.WaterVolumeResourceAssembler;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.WaterStationResource;

/**
 * Builds the water station response.
 *
 * @author Student Full Name
 */
public final class WaterStationResourceFromEntityAssembler {

    private WaterStationResourceFromEntityAssembler() {
    }

    public static WaterStationResource toResourceFromEntity(WaterStation waterStation) {
        return new WaterStationResource(waterStation.getId(), waterStation.getStationCode(), waterStation.getLocationCode(),
                WaterVolumeResourceAssembler.toResourceFromValueObject(waterStation.getAvailableVolume()),
                waterStation.getActiveOrderId(), waterStation.getStationStatus().name());
    }
}
