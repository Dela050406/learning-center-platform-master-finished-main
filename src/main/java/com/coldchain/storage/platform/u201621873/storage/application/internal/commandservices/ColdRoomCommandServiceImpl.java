package com.coldchain.storage.platform.u201621873.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.CapacityUnit;
import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u201621873.storage.application.commands.SeedColdRoomsCommand;
import com.coldchain.storage.platform.u201621873.storage.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u201621873.storage.domain.repositories.ColdRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds the cold room catalog.
 *
 * @author Student Full Name
 */
@Service
@RequiredArgsConstructor
public class ColdRoomCommandServiceImpl implements ColdRoomCommandService {

    private final ColdRoomRepository coldRoomRepository;

    @Override
    @Transactional
    public void handle(SeedColdRoomsCommand command) {
        if (!coldRoomRepository.isEmpty()) return;
        List.of(
                room("CC-420001", "LIM01", "12000", CapacityUnit.KG),
                room("CC-420002", "LIM02", "85.5", CapacityUnit.TON),
                room("CC-420003", "LIM03", "0", CapacityUnit.KG),
                room("CC-420004", "LIM04", "6450.75", CapacityUnit.KG)
        ).forEach(coldRoomRepository::save);
    }

    private ColdRoom room(String roomCode, String locationCode, String amount, CapacityUnit unit) {
        return new ColdRoom(roomCode, locationCode, new StorageCapacity(new BigDecimal(amount), unit));
    }
}
