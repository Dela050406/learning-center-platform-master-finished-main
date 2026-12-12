package com.agroflow.irrigation.platform.u201621873.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u201621873.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u201621873.shared.application.result.Result;
import com.agroflow.irrigation.platform.u201621873.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.SupplyOrder;

/**
 * Write operations on supply orders.
 *
 * @author Student Full Name
 */
public interface SupplyOrderCommandService {

    /**
     * @param command order data
     * @return the registered order, or the reason it was rejected
     */
    Result<SupplyOrder, ApplicationError> handle(CreateSupplyOrderCommand command);
}
