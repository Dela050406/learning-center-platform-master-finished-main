package com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

/**
 * Storage capacity as exposed by the API.
 *
 * @param amount numeric amount with up to two decimals
 * @param unit   KG or TON
 * @author Student Full Name
 */
public record StorageCapacityResource(
        @NotNull(message = "{validation.not-null}")
        @Schema(example = "2250.50")
        BigDecimal amount,

        @NotNull(message = "{validation.not-null}")
        @Pattern(regexp = "KG|TON", message = "{validation.capacity.unit.invalid}")
        @Schema(example = "KG", allowableValues = {"KG", "TON"})
        String unit) {
}
