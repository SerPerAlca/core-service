package com.eternum.core.entity.repository;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "ENEMIES")
public class EnemyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "SPECIES_TYPE", nullable = false)
    private String speciesType;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "BASE_STATS_ID", nullable = false)
    private Long baseStatsId;

    @Column(name = "DESCRIPTION", nullable = false)
    private String description;

    @Column(name = "IS_BOSS", nullable = false)
    private Boolean isBoss;

    @Column(name = "REWARD")
    private String reward;

    @Column(name = "EXP_POINTS")
    private Integer expPoints;

    @Column(name = "EVENT_TRIGGER")
    private String event_trigger;

    @Column(name = "PORTRAIT_IMAGE_URL", nullable = false)
    private String portraitImageUrl;
}
