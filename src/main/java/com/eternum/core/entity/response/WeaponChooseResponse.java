package com.eternum.core.entity.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeaponChooseResponse {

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
}
