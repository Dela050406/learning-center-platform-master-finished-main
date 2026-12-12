package com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u201621873.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.agroflow.irrigation.platform.u201621873.shared.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.exceptions.OrderRejectedException;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.valueobjects.OrderRejection;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.valueobjects.StationStatus;
import lombok.Getter;

import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Water station with a single, exclusive reception point.
 *
 * @author Student Full Name
 */
@Getter
public class WaterStation extends AbstractDomainAggregateRoot<WaterStation> {

    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("AF-\\d{6}");

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;
    /** Concurrency token read with the aggregate; the domain only carries it. */
    private final Long version;

    /** Creates a new, unoccupied water station. */
    public WaterStation(String stationCode, String locationCode, WaterVolume availableVolume) {
        this(null, stationCode, locationCode, availableVolume, null, null);
    }

    /** Rebuilds an existing water station. */
    public WaterStation(Long id, String stationCode, String locationCode, WaterVolume availableVolume,
                        Long activeOrderId, Long version) {
        if (stationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()) {
            throw new IllegalArgumentException("validation.station-code.format");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("validation.location-code.required");
        }
        if (availableVolume == null) {
            throw new IllegalArgumentException("validation.volume.amount.required");
        }
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeOrderId = activeOrderId;
        this.version = version;
    }

    /** @return the availability derived from volume and occupation */
    public StationStatus getStationStatus() {
        return availableVolume.isPositive() && activeOrderId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    /** @return true only when the station is AVAILABLE */
    public boolean isEligibleForSupply() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    /**
     * @param requested volume to book
     * @return the first rule that rejects the order, or empty when it is acceptable
     */
    public Optional<OrderRejection> findRejectionFor(WaterVolume requested) {
        if (!isEligibleForSupply()) return Optional.of(OrderRejection.STATION_UNAVAILABLE);
        if (!availableVolume.hasSameUnit(requested)) return Optional.of(OrderRejection.UNIT_MISMATCH);
        if (requested.exceeds(availableVolume)) return Optional.of(OrderRejection.INSUFFICIENT_VOLUME);
        return Optional.empty();
    }

    /**
     * @param orderId order identifier
     * @return true when that order already occupies this station
     */
    public boolean hasProcessed(Long orderId) {
        return orderId.equals(activeOrderId);
    }

    /**
     * Commits volume and occupies the reception point.
     *
     * @param orderId order identifier
     * @param requested volume to commit
     * @throws OrderRejectedException when the station cannot accept the order
     */
    public void assignOrder(Long orderId, WaterVolume requested) {
        findRejectionFor(requested).ifPresent(rejection -> {
            throw new OrderRejectedException(rejection);
        });
        availableVolume = availableVolume.subtract(requested);
        activeOrderId = orderId;
    }
}
