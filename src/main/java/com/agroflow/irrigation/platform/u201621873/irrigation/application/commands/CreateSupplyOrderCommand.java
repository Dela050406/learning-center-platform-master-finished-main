package com.agroflow.irrigation.platform.u201621873.irrigation.application.commands;

import com.agroflow.irrigation.platform.u201621873.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

/**
 * Intent to register a supply order.
 *
 * @author Student Full Name
 */
public record CreateSupplyOrderCommand(Long stationId, String farmCode, WaterVolume requestedVolume,
                                       LocalDateTime requestedAt) {
}
