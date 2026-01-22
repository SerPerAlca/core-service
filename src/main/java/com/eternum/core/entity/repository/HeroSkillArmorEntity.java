package com.eternum.core.entity.repository;

import com.eternum.core.entity.repository.id.HeroSkillArmorId;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "HERO_SKILL_ARMORS")
@Data
public class HeroSkillArmorEntity {

    @EmbeddedId
    private HeroSkillArmorId id;
}
