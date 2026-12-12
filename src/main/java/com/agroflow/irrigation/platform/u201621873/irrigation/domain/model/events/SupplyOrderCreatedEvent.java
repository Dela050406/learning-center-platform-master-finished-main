package com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.events;

import com.agroflow.irrigation.platform.u201621873.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

/**
 * Domain event raised when a supply order is registered.
 *
 * @param stationId            booked water station
 * @param orderId         generated order identifier
 * @param requestedVolume volume to commit
 * @param requestedAt       request date and time
 * @author Student Full Name
 */
public record SupplyOrderCreatedEvent(Long stationId, Long orderId, WaterVolume requestedVolume,
                                      LocalDateTime requestedAt) {
}
