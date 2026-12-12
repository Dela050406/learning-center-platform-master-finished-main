package com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u201621873.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumePersistenceEmbeddable;
import com.agroflow.irrigation.platform.u201621873.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

/**
 * Persistence entity of a water station.
 *
 * @author Student Full Name
 */
@Entity
@Table(name = "water_station")
@Getter
@Setter
public class WaterStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(length = 9, nullable = false, unique = true)
    private String stationCode;

    @Column(nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverride(name = "amount", column = @Column(name = "available_volume_amount", precision = 15, scale = 2, nullable = false))
    @AttributeOverride(name = "unit", column = @Column(name = "available_volume_unit", length = 3, nullable = false))
    private WaterVolumePersistenceEmbeddable availableVolume;

    private Long activeOrderId;

    @Version
    private Long version;
}
