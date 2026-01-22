package com.eternum.core.database.repository;

import com.eternum.core.entity.model.EnemyCombatModel;
import com.eternum.core.entity.repository.CombatTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CombatTemplateRepository extends JpaRepository<CombatTemplateEntity, Long> {

    @Query("""
            SELECT new com.eternum.core.entity.model.EnemyCombatModel(
                e.id,
                e.name,
                e.description,
                e.isBoss,
                e.expPoints,
                e.portraitImageUrl,
                cte.quantity,
                bs.physicalAttack,
                bs.magicAttack,
                bs.evasion,
                bs.mana,
                bs.vitality,
                bs.physicalDefense,
                bs.magicDefense,
                bs.movement
            )
            FROM CombatTemplateEntity ct
            JOIN CombatTemplateEnemyEntity cte ON ct.id = cte.id.combatTemplateId
            JOIN EnemyEntity e ON cte.id.enemyId = e.id
            JOIN BaseStatsEntity bs ON e.baseStatsId = bs.id
            WHERE ct.sceneId = :sceneId
              AND ct.difficultyLevel = :difficulty
            """)
    List<EnemyCombatModel> findEnemiesWithStats(Long sceneId, Integer difficulty);
}
