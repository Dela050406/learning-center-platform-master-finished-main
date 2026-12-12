package com.coldchain.storage.platform.u201621873.storage.application.queryservices;

import com.coldchain.storage.platform.u201621873.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.ColdRoom;

import java.util.List;

/**
 * Read operations on cold rooms.
 *
 * @author Student Full Name
 */
public interface ColdRoomQueryService {

    List<ColdRoom> handle(GetAllColdRoomsQuery query);
}
