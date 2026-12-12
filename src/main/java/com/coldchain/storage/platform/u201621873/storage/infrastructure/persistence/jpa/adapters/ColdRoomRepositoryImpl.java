package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u201621873.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u201621873.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.assemblers.ColdRoomPersistenceAssembler;
import com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Adapter of the cold room port over Spring Data JPA.
 *
 * @author Student Full Name
 */
@Repository
@RequiredArgsConstructor
public class ColdRoomRepositoryImpl implements ColdRoomRepository {

    private final ColdRoomPersistenceRepository coldRoomPersistenceRepository;

    @Override
    public Optional<ColdRoom> findById(Long id) {
        return coldRoomPersistenceRepository.findById(id).map(ColdRoomPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<ColdRoom> findAll() {
        return coldRoomPersistenceRepository.findAll().stream()
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public ColdRoom save(ColdRoom coldRoom) {
        // The version read with the aggregate travels back untouched, so a stale write fails here.
        var entity = coldRoomPersistenceRepository.saveAndFlush(
                ColdRoomPersistenceAssembler.toPersistenceFromDomain(coldRoom));
        return ColdRoomPersistenceAssembler.toDomainFromPersistence(entity);
    }

    @Override
    public boolean isEmpty() {
        return coldRoomPersistenceRepository.count() == 0;
    }
}
