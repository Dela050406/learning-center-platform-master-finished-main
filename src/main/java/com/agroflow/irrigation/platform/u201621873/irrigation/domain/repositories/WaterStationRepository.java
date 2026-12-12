package com.agroflow.irrigation.platform.u201621873.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;
import java.util.Optional;

/**
 * Domain port for water station persistence.
 *
 * @author Student Full Name
 */
public interface WaterStationRepository {

    Optional<WaterStation> findById(Long id);

    List<WaterStation> findAll();

    WaterStation save(WaterStation waterStation);

    boolean isEmpty();
}
