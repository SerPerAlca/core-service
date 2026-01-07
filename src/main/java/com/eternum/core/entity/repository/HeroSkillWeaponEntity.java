package com.eternum.core.entity.repository;

import com.eternum.core.entity.repository.id.HeroSkillWeaponId;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "HERO_SKILL_WEAPONS")
@Data
public class HeroSkillWeaponEntity {

    @EmbeddedId
    private HeroSkillWeaponId id;

}
