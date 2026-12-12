package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

/**
 * Water volume as exposed by the API.
 *
 * @param amount numeric amount with up to two decimals
 * @param unit   M3 or L
 * @author Student Full Name
 */
public record WaterVolumeResource(
        @NotNull(message = "{validation.not-null}")
        @Schema(example = "18.5")
        BigDecimal amount,

        @NotNull(message = "{validation.not-null}")
        @Pattern(regexp = "M3|L", message = "{validation.volume.unit.invalid}")
        @Schema(example = "M3", allowableValues = {"M3", "L"})
        String unit) {
}
