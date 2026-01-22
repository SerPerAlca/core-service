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
@Table(name = "ARMORS")
public class ArmorEntity {

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "RARITY", nullable = false)
    private String rarity;

    @Column(name = "ARMOR_TYPE", nullable = false)
    private String armorType;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "DESCRIPTION", nullable = false)
    private String description;

    @Column(name = "IMAGE_PATH", nullable = false)
    private String imagePath;

    @Column(name = "PHYSICAL_DEFENSE")
    private Integer physicalDefense;

    @Column(name = "MAGIC_DEFENSE")
    private Integer magicDefense;

    @Column(name = "UNLOCK_LEVEL", nullable = false)
    private Integer unlockLevel;

    @Column(name = "WEIGHT", nullable = false)
    private Integer weight;

    @Column(name = "SPECIAL_CONDITION")
    private String specialCondition;
}
