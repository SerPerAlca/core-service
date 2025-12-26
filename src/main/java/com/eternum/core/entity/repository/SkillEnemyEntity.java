package com.eternum.core.entity.repository;

import com.eternum.core.entity.repository.id.SkillEnemyId;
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
@Table(name = "SKILLS_ENEMIES")
public class SkillEnemyEntity {

    @EmbeddedId
    private SkillEnemyId id;

    @Column(name = "USE_LIMIT", nullable = false)
    private Integer useLimit;
}
