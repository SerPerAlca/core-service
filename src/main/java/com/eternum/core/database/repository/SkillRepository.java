package com.eternum.core.database.repository;

import com.eternum.core.entity.model.SkillEnemyModel;
import com.eternum.core.entity.repository.SkillEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SkillRepository extends JpaRepository<SkillEntity, Long> {

    @Query("""
                SELECT new com.eternum.core.entity.model.SkillEnemyModel(
                    s.name,
                    s.description,
                    ske.useLimit,
                    ske.id.enemyId
                )
                FROM SkillEnemyEntity ske
                JOIN SkillEntity s ON ske.id.skillId = s.id
                WHERE ske.id.enemyId IN :enemyIds
            """)
    List<SkillEnemyModel> findSkillsByEnemyIds(List<Long> enemyIds);
}
