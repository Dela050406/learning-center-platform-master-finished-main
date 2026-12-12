package com.coldchain.storage.platform.u201621873.storage.domain.repositories;

import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

/**
 * Domain port for cold room persistence.
 *
 * @author Student Full Name
 */
public interface ColdRoomRepository {

    Optional<ColdRoom> findById(Long id);

    List<ColdRoom> findAll();

    ColdRoom save(ColdRoom coldRoom);

    boolean isEmpty();
}
