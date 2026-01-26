package com.eternum.core.entity.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class StartingWeaponsModel {

    private Long weaponId;

    private String name;

    private String description;

    private String rarityCode;

    private String rarityName;

    private String rarityColor;

    private String imagePath;

    //Stats
    private Integer weight;
    private Integer unlockLevel;
    private String specialCondition;

    private Integer physicalAttack;
    private Integer magicAttack;
    private String weaponType;

    // CONSTRUCTOR MANUAL PARA JPQL (Blindado contra errores de orden)
    public StartingWeaponsModel(final Long weaponId, final String name, final String description, final String rarityCode,
                                final String rarityName, final String rarityColor, final String imagePath, final Integer weight,
                                final Integer unlockLevel, final String specialCondition, final Integer physicalAttack,
                                final Integer magicAttack, final String weaponType) {
        this.weaponId = weaponId;
        this.name = name;
        this.description = description;
        this.rarityCode = rarityCode;
        this.rarityName = rarityName;
        this.rarityColor = rarityColor;
        this.imagePath = imagePath;
        this.weight = weight;
        this.unlockLevel = unlockLevel;
        this.specialCondition = specialCondition;
        this.physicalAttack = physicalAttack;
        this.magicAttack = magicAttack;
        this.weaponType = weaponType;
    }
}
