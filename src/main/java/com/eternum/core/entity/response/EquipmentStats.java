package com.eternum.core.entity.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EquipmentStats {

    // Común
    private Integer weight;
    private Integer unlockLevel;
    private String specialCondition;

    // Armas
    private Integer physicalAttack;
    private Integer magicAttack;
    private String weaponType;

    // Armaduras
    private Integer physicalDefense;
    private Integer magicDefense;
    private String armorType;

}
