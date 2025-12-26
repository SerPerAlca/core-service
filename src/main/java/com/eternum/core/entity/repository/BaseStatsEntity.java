package com.eternum.core.entity.repository;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "BASE_STATS")
public class BaseStatsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "PHYSICAL_ATTACK")
    private Integer physicalAttack;

    @Column(name = "MAGIC_ATTACK")
    private Integer magicAttack;

    @Column(name = "EVASION")
    private Integer evasion;

    @Column(name = "MANA")
    private Integer mana;

    @Column(name = "VITALITY")
    private Integer vitality;

    @Column(name = "PHYSICAL_DEFENSE")
    private Integer physicalDefense;

    @Column(name = "MAGIC_DEFENSE")
    private Integer magicDefense;

    @Column(name = "MOVEMENT")
    private Integer movement;
}
