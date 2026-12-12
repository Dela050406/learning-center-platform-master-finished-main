package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.WaterVolumeResource;

/**
 * Water station as exposed by the API.
 *
 * @author Student Full Name
 */
public record WaterStationResource(Long id, String stationCode, String locationCode,
                                   WaterVolumeResource availableVolume, Long activeOrderId, String stationStatus) {
}
