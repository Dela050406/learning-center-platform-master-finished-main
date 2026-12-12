package com.coldchain.storage.platform.u201621873.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u201621873.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u201621873.storage.domain.repositories.ColdRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Commits the booked capacity on the cold room, inside the booking transaction.
 *
 * @author Student Full Name
 */
@Service
@RequiredArgsConstructor
public class StorageBookingCreatedEventHandler {

    private final ColdRoomRepository coldRoomRepository;

    /** @param event booking creation; ignored when already processed */
    @EventListener
    @Transactional(propagation = Propagation.MANDATORY)
    public void on(StorageBookingCreatedEvent event) {
        var coldRoom = coldRoomRepository.findById(event.roomId())
                .orElseThrow(() -> new IllegalStateException("Cold room disappeared: " + event.roomId()));
        if (coldRoom.hasProcessed(event.bookingId())) return;
        coldRoom.assignBooking(event.bookingId(), event.requestedCapacity());
        coldRoomRepository.save(coldRoom);
    }
}
