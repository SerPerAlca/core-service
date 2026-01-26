package com.eternum.core.database.repository;

import com.eternum.core.entity.model.StartingWeaponsModel;
import com.eternum.core.entity.repository.WeaponEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WeaponRepository extends JpaRepository<WeaponEntity, Long> {

    @Query("""
            SELECT new com.eternum.core.entity.model.StartingWeaponsModel(
                w.id,
                w.name,
                w.description,
                w.rarity,
                r.description,
                r.colorHex,
                w.imagePath,
                w.weight,
                w.unlockLevel,
                w.specialCondition,
                w.physicalAttack,
                w.magicAttack,
                wt.description
            )
            FROM WeaponEntity w
            JOIN RarityLevelEntity r ON w.rarity = r.code 
            JOIN WeaponTypeEntity wt ON w.weaponTypeCode = wt.code
            WHERE w.id IN :startingWeapons
            """)
    List<StartingWeaponsModel> getStartingWeapons(@Param("startingWeapons") final List<Long> startingWeapons);
}
