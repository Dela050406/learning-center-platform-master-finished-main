package com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.assemblers.WaterStationPersistenceAssembler;
import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.repositories.WaterStationPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Adapter of the water station port over Spring Data JPA.
 *
 * @author Student Full Name
 */
@Repository
@RequiredArgsConstructor
public class WaterStationRepositoryImpl implements WaterStationRepository {

    private final WaterStationPersistenceRepository waterStationPersistenceRepository;

    @Override
    public Optional<WaterStation> findById(Long id) {
        return waterStationPersistenceRepository.findById(id).map(WaterStationPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<WaterStation> findAll() {
        return waterStationPersistenceRepository.findAll().stream()
                .map(WaterStationPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public WaterStation save(WaterStation waterStation) {
        // The version read with the aggregate travels back untouched, so a stale write fails here.
        var entity = waterStationPersistenceRepository.saveAndFlush(
                WaterStationPersistenceAssembler.toPersistenceFromDomain(waterStation));
        return WaterStationPersistenceAssembler.toDomainFromPersistence(entity);
    }

    @Override
    public boolean isEmpty() {
        return waterStationPersistenceRepository.count() == 0;
    }
}
