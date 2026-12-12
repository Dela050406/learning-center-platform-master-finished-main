package com.coldchain.storage.platform.u201621873.storage.domain.model.exceptions;

import com.coldchain.storage.platform.u201621873.storage.domain.model.valueobjects.BookingRejection;
import lombok.Getter;

/**
 * Raised when a cold room rejects a booking while being updated.
 *
 * @author Student Full Name
 */
@Getter
public class BookingRejectedException extends RuntimeException {

    private final BookingRejection rejection;

    public BookingRejectedException(BookingRejection rejection) {
        super(rejection.name());
        this.rejection = rejection;
    }
}
