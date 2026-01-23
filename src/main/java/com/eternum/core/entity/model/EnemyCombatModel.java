package com.eternum.core.entity.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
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

    private List<SkillEnemyModel> skills = new ArrayList<>();

    public EnemyCombatModel(final Long id, final String name, final String description, final Boolean isBoss, final Integer expPoints, final String imagePath,
                            final Integer quantity, final Integer physicalAttack, final Integer magicAttack, final Integer evasion, final Integer mana,
                            final Integer vitality, final Integer physicalDefense, final Integer magicDefense, final Integer movement) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.isBoss = isBoss;
        this.expPoints = expPoints;
        this.imagePath = imagePath;
        this.quantity = quantity;
        this.physicalAttack = physicalAttack;
        this.magicAttack = magicAttack;
        this.evasion = evasion;
        this.mana = mana;
        this.vitality = vitality;
        this.physicalDefense = physicalDefense;
        this.magicDefense = magicDefense;
        this.movement = movement;

        this.skills = new ArrayList<>();
    }
}
