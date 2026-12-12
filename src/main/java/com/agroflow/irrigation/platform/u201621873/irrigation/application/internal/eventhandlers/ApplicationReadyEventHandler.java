package com.agroflow.irrigation.platform.u201621873.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u201621873.irrigation.application.commands.SeedWaterStationsCommand;
import com.agroflow.irrigation.platform.u201621873.irrigation.application.commandservices.WaterStationCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Seeds data once the application is ready.
 *
 * @author Student Full Name
 */
@Service
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {

    private final WaterStationCommandService waterStationCommandService;

    @EventListener
    public void on(ApplicationReadyEvent event) {
        waterStationCommandService.handle(new SeedWaterStationsCommand());
    }
}
