package com.coldchain.storage.platform.u201621873.storage.application.internal.queryservices;

import com.coldchain.storage.platform.u201621873.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u201621873.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u201621873.storage.domain.repositories.ColdRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Answers cold room queries.
 *
 * @author Student Full Name
 */
@Service
@RequiredArgsConstructor
public class ColdRoomQueryServiceImpl implements ColdRoomQueryService {

    private final ColdRoomRepository coldRoomRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ColdRoom> handle(GetAllColdRoomsQuery query) {
        return coldRoomRepository.findAll();
    }
}
