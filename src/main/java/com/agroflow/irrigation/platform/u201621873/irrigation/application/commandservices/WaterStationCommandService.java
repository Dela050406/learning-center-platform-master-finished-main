package com.agroflow.irrigation.platform.u201621873.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u201621873.irrigation.application.commands.SeedWaterStationsCommand;

/**
 * Write operations on water stations.
 *
 * @author Student Full Name
 */
public interface WaterStationCommandService {

    /** @param command seeding request; does nothing when stations already exist */
    void handle(SeedWaterStationsCommand command);
}
