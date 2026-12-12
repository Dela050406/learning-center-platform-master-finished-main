package com.coldchain.storage.platform.u201621873.storage.infrastructure.persistence.jpa.embeddables;

import com.coldchain.storage.platform.u201621873.shared.domain.model.valueobjects.CapacityUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Persistence representation of a storage capacity.
 *
 * @author Student Full Name
 */
@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StorageCapacityPersistenceEmbeddable {

    @Column(precision = 15, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(length = 3, nullable = false)
    private CapacityUnit unit;
}
