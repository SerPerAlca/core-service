package com.eternum.core.domain.service;

import com.eternum.core.database.repository.CombatTemplateRepository;
import com.eternum.core.domain.mapper.CombatSceneDetailMapper;
import com.eternum.core.entity.model.EnemyCombatModel;
import com.eternum.core.entity.response.CombatSceneDetail;
import com.eternum.core.entity.response.LootReward;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.Collections.nCopies;

@Service
@RequiredArgsConstructor
public class CombatServiceImpl implements CombatService {

    private final CombatTemplateRepository combatTemplateRepository;

    private final LootService lootService;

    private final CombatSceneDetailMapper combatSceneDetailMapper;

    @Override
    public CombatSceneDetail getCombatSceneDetail(final Long sceneId, final Integer difficulty) {

        final List<EnemyCombatModel> uniqueEnemies = this.combatTemplateRepository.findEnemiesWithStats(sceneId, difficulty);

        final List<EnemyCombatModel> expandedEnemies = uniqueEnemies.stream()
                .flatMap(model -> nCopies(model.getQuantity(), model).stream())
                .toList();

        final List<Long> enemyIds = expandedEnemies.stream()
                .map(EnemyCombatModel::getId)
                .toList();

        final List<LootReward> rewards = this.lootService.calculateCombatLoot(enemyIds);

        final Integer expPointsTotal = expandedEnemies.stream()
                .mapToInt(EnemyCombatModel::getExpPoints)
                .sum();

        return this.combatSceneDetailMapper.toSceneDetail(expandedEnemies, expPointsTotal, rewards);
    }

}
