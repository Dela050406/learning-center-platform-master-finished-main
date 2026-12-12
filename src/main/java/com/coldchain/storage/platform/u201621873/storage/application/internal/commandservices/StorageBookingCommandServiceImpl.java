package com.coldchain.storage.platform.u201621873.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u201621873.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u201621873.shared.application.result.Result;
import com.coldchain.storage.platform.u201621873.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u201621873.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u201621873.storage.domain.model.exceptions.BookingRejectedException;
import com.coldchain.storage.platform.u201621873.storage.domain.model.valueobjects.BookingRejection;
import com.coldchain.storage.platform.u201621873.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u201621873.storage.domain.repositories.StorageBookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * Registers bookings and their effect on the cold room in a single transaction.
 *
 * @author Student Full Name
 */
@Service
@RequiredArgsConstructor
public class StorageBookingCommandServiceImpl implements StorageBookingCommandService {

    private final ColdRoomRepository coldRoomRepository;
    private final StorageBookingRepository storageBookingRepository;
    private final TransactionTemplate transactionTemplate;

    @Override
    public Result<StorageBooking, ApplicationError> handle(CreateStorageBookingCommand command) {
        // Data invariants are checked first (400), before any lookup.
        var booking = new StorageBooking(command.roomId(), command.customerCode(),
                command.requestedCapacity(), command.requestedAt());
        try {
            // Catching outside the template guarantees the rollback has already happened.
            return transactionTemplate.execute(status -> {
                var result = register(booking);
                if (result.isFailure()) status.setRollbackOnly();
                return result;
            });
        } catch (BookingRejectedException exception) {
            return Result.failure(toError(exception.getRejection()));
        } catch (ConcurrencyFailureException exception) {
            return Result.failure(ApplicationError.conflict("cold_room", "error.cold-room.concurrency"));
        }
    }

    private Result<StorageBooking, ApplicationError> register(StorageBooking booking) {
        var coldRoom = coldRoomRepository.findById(booking.getRoomId());
        if (coldRoom.isEmpty()) {
            return Result.failure(ApplicationError.notFound("cold_room", booking.getRoomId().toString()));
        }
        var rejection = coldRoom.get().findRejectionFor(booking.getRequestedCapacity());
        if (rejection.isPresent()) {
            return Result.failure(toError(rejection.get()));
        }
        // Saving publishes StorageBookingCreatedEvent, which updates the room synchronously.
        return Result.success(storageBookingRepository.save(booking));
    }

    private ApplicationError toError(BookingRejection rejection) {
        return switch (rejection) {
            case ROOM_UNAVAILABLE -> ApplicationError.conflict("cold_room", "error.cold-room.unavailable");
            case UNIT_MISMATCH -> ApplicationError.businessRuleViolation("capacity-unit", "error.capacity.unit-mismatch");
            case INSUFFICIENT_CAPACITY -> ApplicationError.businessRuleViolation("available-capacity", "error.capacity.insufficient");
        };
    }
}
