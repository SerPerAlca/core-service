package com.eternum.core.entity.repository.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class CombatTemplateEnemyId {

    @Column(name = "COMBAT_TEMPLATE_ID")
    private Long combatTemplateId;

    @Column(name = "ENEMY_ID")
    private Long enemyId;
}
