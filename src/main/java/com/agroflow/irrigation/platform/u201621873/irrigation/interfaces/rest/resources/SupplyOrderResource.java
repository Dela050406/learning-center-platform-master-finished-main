package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.WaterVolumeResource;

/**
 * Order as exposed by the API.
 *
 * @author Student Full Name
 */
public record SupplyOrderResource(Long id, Long stationId, String farmCode,
                                  WaterVolumeResource requestedVolume, String requestedAt,
                                  String orderStatus) {
}
