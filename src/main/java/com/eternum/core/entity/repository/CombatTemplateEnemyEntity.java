package com.eternum.core.entity.repository;

import com.eternum.core.entity.repository.id.CombatTemplateEnemyId;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "COMBAT_TEMPLATES_ENEMIES")
public class CombatTemplateEnemyEntity {

    @EmbeddedId
    private CombatTemplateEnemyId id;

    @Column(name = "QUANTITY")
    private Integer quantity;

}
