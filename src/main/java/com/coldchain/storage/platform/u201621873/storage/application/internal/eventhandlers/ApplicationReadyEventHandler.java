package com.coldchain.storage.platform.u201621873.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u201621873.storage.application.commands.SeedColdRoomsCommand;
import com.coldchain.storage.platform.u201621873.storage.application.commandservices.ColdRoomCommandService;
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

    private final ColdRoomCommandService coldRoomCommandService;

    @EventListener
    public void on(ApplicationReadyEvent event) {
        coldRoomCommandService.handle(new SeedColdRoomsCommand());
    }
}
