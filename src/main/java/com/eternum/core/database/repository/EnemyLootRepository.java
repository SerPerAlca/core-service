package com.eternum.core.database.repository;

import com.eternum.core.entity.repository.EnemyLootEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnemyLootRepository extends JpaRepository<EnemyLootEntity,Long>  {

    List<EnemyLootEntity> findByEnemyId(Long enemyId);
}
