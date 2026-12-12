package com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u201621873.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.agroflow.irrigation.platform.u201621873.shared.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.valueobjects.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

/**
 * Reservation of water volume in a water station.
 *
 * @author Student Full Name
 */
@Getter
@AllArgsConstructor
public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {

    private static final ZoneId BUSINESS_ZONE = ZoneId.of("America/Lima");
    private static final Pattern FARM_CODE_PATTERN = Pattern.compile("[A-Z]{3}\\d{3}");

    private final Long id;
    private final Long stationId;
    private final String farmCode;
    private final WaterVolume requestedVolume;
    private final OrderStatus orderStatus;
    private final LocalDateTime requestedAt;

    /** Creates a new PENDING order, enforcing its invariants. */
    public SupplyOrder(Long stationId, String farmCode, WaterVolume requestedVolume,
                       LocalDateTime requestedAt) {
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("validation.station-id.positive");
        }
        if (farmCode == null || !FARM_CODE_PATTERN.matcher(farmCode).matches()) {
            throw new IllegalArgumentException("validation.farm-code.format");
        }
        if (requestedVolume == null || !requestedVolume.isPositive()) {
            throw new IllegalArgumentException("validation.volume.amount.positive");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(BUSINESS_ZONE))) {
            throw new IllegalArgumentException("validation.requested-at.future");
        }
        this.id = null;
        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = requestedVolume;
        this.orderStatus = OrderStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    /** Registers the creation event. Must be called once the identifier exists. */
    public void onCreated() {
        registerDomainEvent(new SupplyOrderCreatedEvent(stationId, id, requestedVolume, requestedAt));
    }
}
