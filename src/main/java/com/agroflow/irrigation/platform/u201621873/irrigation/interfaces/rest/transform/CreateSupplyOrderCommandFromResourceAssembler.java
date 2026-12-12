package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform.WaterVolumeResourceAssembler;
import com.agroflow.irrigation.platform.u201621873.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.CreateSupplyOrderResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

/**
 * Builds the order command from the request.
 *
 * @author Student Full Name
 */
public final class CreateSupplyOrderCommandFromResourceAssembler {

    private CreateSupplyOrderCommandFromResourceAssembler() {
    }

    public static CreateSupplyOrderCommand toCommandFromResource(CreateSupplyOrderResource resource) {
        return new CreateSupplyOrderCommand(resource.stationId(), resource.farmCode(),
                WaterVolumeResourceAssembler.toValueObjectFromResource(resource.requestedVolume()),
                parse(resource.requestedAt()));
    }

    private static LocalDateTime parse(String value) {
        try {
            return LocalDateTime.parse(value, DateTimeFormats.DATE_TIME);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("validation.requested-at.format");
        }
    }
}
