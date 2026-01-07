package com.eternum.core.database.repository;

import com.eternum.core.entity.model.WeaponTypeHeroModel;
import com.eternum.core.entity.repository.HeroSkillWeaponEntity;
import com.eternum.core.entity.repository.id.HeroSkillWeaponId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface HeroSkillWeaponRepository extends JpaRepository<HeroSkillWeaponEntity, HeroSkillWeaponId> {

    @Query("""
        SELECT new com.eternum.core.entity.model.WeaponTypeHeroModel(
            weapon.code,
            weapon.description,
            heroWeapon.id.heroeCode)
        FROM 
            HeroSkillWeaponEntity heroWeapon
        JOIN 
            WeaponTypeEntity weapon 
            ON heroWeapon.id.weaponTypeCode = weapon.code
    """)
    List<WeaponTypeHeroModel> findAllWeaponTypesWithHeroCode();
}
