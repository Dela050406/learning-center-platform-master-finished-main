package com.agroflow.irrigation.platform.u201621873.irrigation.application.queryservices;

import com.agroflow.irrigation.platform.u201621873.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;

/**
 * Read operations on water stations.
 *
 * @author Student Full Name
 */
public interface WaterStationQueryService {

    List<WaterStation> handle(GetAllWaterStationsQuery query);
}
