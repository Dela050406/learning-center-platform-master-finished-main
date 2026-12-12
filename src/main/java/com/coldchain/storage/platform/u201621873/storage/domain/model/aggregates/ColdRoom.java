package com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u201621873.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u201621873.storage.domain.model.exceptions.BookingRejectedException;
import com.coldchain.storage.platform.u201621873.storage.domain.model.valueobjects.BookingRejection;
import com.coldchain.storage.platform.u201621873.storage.domain.model.valueobjects.RoomStatus;
import lombok.Getter;

import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Cold room with a single, exclusive reception point.
 *
 * @author Student Full Name
 */
@Getter
public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {

    private static final Pattern ROOM_CODE_PATTERN = Pattern.compile("CC-\\d{6}");

    private final Long id;
    private final String roomCode;
    private final String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;
    /** Concurrency token read with the aggregate; the domain only carries it. */
    private final Long version;

    /** Creates a new, unoccupied cold room. */
    public ColdRoom(String roomCode, String locationCode, StorageCapacity availableCapacity) {
        this(null, roomCode, locationCode, availableCapacity, null, null);
    }

    /** Rebuilds an existing cold room. */
    public ColdRoom(Long id, String roomCode, String locationCode, StorageCapacity availableCapacity,
                    Long activeBookingId, Long version) {
        if (roomCode == null || !ROOM_CODE_PATTERN.matcher(roomCode).matches()) {
            throw new IllegalArgumentException("validation.room-code.format");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("validation.location-code.required");
        }
        if (availableCapacity == null) {
            throw new IllegalArgumentException("validation.capacity.amount.required");
        }
        this.id = id;
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.availableCapacity = availableCapacity;
        this.activeBookingId = activeBookingId;
        this.version = version;
    }

    /** @return the availability derived from capacity and occupation */
    public RoomStatus getRoomStatus() {
        return availableCapacity.isPositive() && activeBookingId == null
                ? RoomStatus.AVAILABLE
                : RoomStatus.UNAVAILABLE;
    }

    /** @return true only when the room is AVAILABLE */
    public boolean isEligibleForBooking() {
        return getRoomStatus() == RoomStatus.AVAILABLE;
    }

    /**
     * @param requested capacity to book
     * @return the first rule that rejects the booking, or empty when it is acceptable
     */
    public Optional<BookingRejection> findRejectionFor(StorageCapacity requested) {
        if (!isEligibleForBooking()) return Optional.of(BookingRejection.ROOM_UNAVAILABLE);
        if (!availableCapacity.hasSameUnit(requested)) return Optional.of(BookingRejection.UNIT_MISMATCH);
        if (requested.exceeds(availableCapacity)) return Optional.of(BookingRejection.INSUFFICIENT_CAPACITY);
        return Optional.empty();
    }

    /**
     * @param bookingId booking identifier
     * @return true when that booking already occupies this room
     */
    public boolean hasProcessed(Long bookingId) {
        return bookingId.equals(activeBookingId);
    }

    /**
     * Commits capacity and occupies the reception point.
     *
     * @param bookingId booking identifier
     * @param requested capacity to commit
     * @throws BookingRejectedException when the room cannot accept the booking
     */
    public void assignBooking(Long bookingId, StorageCapacity requested) {
        findRejectionFor(requested).ifPresent(rejection -> {
            throw new BookingRejectedException(rejection);
        });
        availableCapacity = availableCapacity.subtract(requested);
        activeBookingId = bookingId;
    }
}
