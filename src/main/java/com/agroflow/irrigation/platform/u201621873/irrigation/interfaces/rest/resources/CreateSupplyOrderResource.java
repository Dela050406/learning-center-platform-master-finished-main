package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.WaterVolumeResource;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

/**
 * Request body to register an order.
 *
 * @author Student Full Name
 */
public record CreateSupplyOrderResource(
        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.station-id.positive}")
        @Schema(example = "1")
        Long stationId,

        @NotNull(message = "{validation.not-null}")
        @Pattern(regexp = "[A-Z]{3}\\d{3}", message = "{validation.farm-code.format}")
        @Schema(example = "AGR456")
        String farmCode,

        @NotNull(message = "{validation.not-null}")
        @Valid
        WaterVolumeResource requestedVolume,

        @NotNull(message = "{validation.not-null}")
        @Schema(example = "2026-12-01 07:00:00", pattern = "yyyy-MM-dd HH:mm:ss")
        String requestedAt) {
}
