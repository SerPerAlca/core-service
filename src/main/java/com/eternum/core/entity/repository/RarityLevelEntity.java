package com.eternum.core.entity.repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "RARITY_LEVELS")
public class RarityLevelEntity {

    @Id
    @Column(name = "CODE")
    private String code;

    @Column(name = "DESCRIPTION", nullable = false)
    private String description;

    @Column(name = "COLOR_HEX", nullable = false)
    private String colorHex;

    @Column(name = "DROP_RATE", nullable = false)
    private BigDecimal dropRate;
}
