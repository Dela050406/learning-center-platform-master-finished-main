package com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.StorageCapacityResource;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

/**
 * Request body to register a booking.
 *
 * @author Student Full Name
 */
public record CreateStorageBookingResource(
        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.room-id.positive}")
        @Schema(example = "1")
        Long roomId,

        @NotNull(message = "{validation.not-null}")
        @Pattern(regexp = "[A-Z]{3}\\d{3}", message = "{validation.customer-code.format}")
        @Schema(example = "CLI782")
        String customerCode,

        @NotNull(message = "{validation.not-null}")
        @Valid
        StorageCapacityResource requestedCapacity,

        @NotNull(message = "{validation.not-null}")
        @Schema(example = "2026-12-01 07:00:00", pattern = "yyyy-MM-dd HH:mm:ss")
        String requestedAt) {
}
