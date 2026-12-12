package com.coldchain.storage.platform.u201621873.storage.application.commandservices;

import com.coldchain.storage.platform.u201621873.storage.application.commands.SeedColdRoomsCommand;

/**
 * Write operations on cold rooms.
 *
 * @author Student Full Name
 */
public interface ColdRoomCommandService {

    /** @param command seeding request; does nothing when rooms already exist */
    void handle(SeedColdRoomsCommand command);
}
