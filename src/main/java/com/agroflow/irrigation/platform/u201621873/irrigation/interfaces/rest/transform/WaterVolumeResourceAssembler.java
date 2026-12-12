package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u201621873.shared.domain.model.valueobjects.VolumeUnit;
import com.agroflow.irrigation.platform.u201621873.shared.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.WaterVolumeResource;

/**
 * Maps water volumes between the API and the domain.
 *
 * @author Student Full Name
 */
public final class WaterVolumeResourceAssembler {

    private WaterVolumeResourceAssembler() {
    }

    public static WaterVolume toValueObjectFromResource(WaterVolumeResource resource) {
        return new WaterVolume(resource.amount(), VolumeUnit.valueOf(resource.unit()));
    }

    public static WaterVolumeResource toResourceFromValueObject(WaterVolume volume) {
        return new WaterVolumeResource(volume.amount(), volume.unit().name());
    }
}
