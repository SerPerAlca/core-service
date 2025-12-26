package com.eternum.core.entity.repository;

import com.eternum.core.entity.repository.id.SkillHeroId;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "SKILLS_HEROES")
public class SkillHeroEntity {

    @EmbeddedId
    private SkillHeroId id;

    @Column(name = "UNLOCK_LEVEL", nullable = false)
    private Integer unlockLevel;

    @Column(name = "MANA_COST", nullable = false)
    private Integer manaCost;
}
