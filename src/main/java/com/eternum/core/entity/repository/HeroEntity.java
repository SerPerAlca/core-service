package com.eternum.core.entity.repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "HEROES")
public class HeroEntity {

    @Id
    @Column(name = "CODE")
    private String code;

    @Column(name = "SPECIES_TYPE", nullable = false)
    private String speciesType;

    @Column(name = "BASE_STATS_ID", nullable = false)
    private Long baseStatsId;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "ALIAS")
    private String alias;

    @Column(name = "DESCRIPTION", nullable = false)
    private String description;

    @Column(name = "PORTRAIT_IMAGE_URL", nullable = false)
    private String portraitImageUrl;
}
