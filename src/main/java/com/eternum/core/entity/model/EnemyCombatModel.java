package com.eternum.core.entity.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnemyCombatModel {

    // Datos del enemigo
    private Long id;
    private String name;
    private String description;
    private Boolean isBoss;
    private Integer expPoints;
    private String imagePath;
    private Integer quantity;

    // Stats de combate
    private Integer physicalAttack;
    private Integer magicAttack;
    private Integer evasion;
    private Integer mana;
    private Integer vitality;
    private Integer physicalDefense;
    private Integer magicDefense;
    private Integer movement;
}
