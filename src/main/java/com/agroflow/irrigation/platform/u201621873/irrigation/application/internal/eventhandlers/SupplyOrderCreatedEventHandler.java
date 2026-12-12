package com.agroflow.irrigation.platform.u201621873.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.repositories.WaterStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Commits the booked volume on the water station, inside the order transaction.
 *
 * @author Student Full Name
 */
@Service
@RequiredArgsConstructor
public class SupplyOrderCreatedEventHandler {

    private final WaterStationRepository waterStationRepository;

    /** @param event order creation; ignored when already processed */
    @EventListener
    @Transactional(propagation = Propagation.MANDATORY)
    public void on(SupplyOrderCreatedEvent event) {
        var waterStation = waterStationRepository.findById(event.stationId())
                .orElseThrow(() -> new IllegalStateException("Water station disappeared: " + event.stationId()));
        if (waterStation.hasProcessed(event.orderId())) return;
        waterStation.assignOrder(event.orderId(), event.requestedVolume());
        waterStationRepository.save(waterStation);
    }
}
