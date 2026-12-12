package com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.exceptions;

import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.valueobjects.OrderRejection;
import lombok.Getter;

/**
 * Raised when a water station rejects an order while being updated.
 *
 * @author Student Full Name
 */
@Getter
public class OrderRejectedException extends RuntimeException {

    private final OrderRejection rejection;

    public OrderRejectedException(OrderRejection rejection) {
        super(rejection.name());
        this.rejection = rejection;
    }
}
