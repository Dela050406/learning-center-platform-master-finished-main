package com.agroflow.irrigation.platform.u201621873.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.SupplyOrder;

/**
 * Domain port for supply order persistence.
 *
 * @author Student Full Name
 */
public interface SupplyOrderRepository {

    SupplyOrder save(SupplyOrder supplyOrder);
}
