package com.eternum.core.domain.service;

import com.eternum.core.database.repository.CombatTemplateRepository;
import com.eternum.core.database.repository.SkillRepository;
import com.eternum.core.domain.mapper.CombatSceneDetailMapper;
import com.eternum.core.entity.model.EnemyCombatModel;
import com.eternum.core.entity.model.SkillEnemyModel;
import com.eternum.core.entity.response.CombatSceneDetail;
import com.eternum.core.entity.response.LootReward;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

@Service
@RequiredArgsConstructor
public class CombatServiceImpl implements CombatService {

    private final CombatTemplateRepository combatTemplateRepository;
    private final SkillRepository skillRepository;

    private final LootService lootService;

    private final CombatSceneDetailMapper combatSceneDetailMapper;

    @Override
    public CombatSceneDetail getCombatSceneDetail(final Long sceneId, final Integer difficulty) {

        // 1. Obtener y preparar enemigos (Fetch + Skills + Expansion)
        final List<EnemyCombatModel> enemies = this.findAndPrepareEnemies(sceneId, difficulty);

        // 2. Calcular recompensas
        final List<LootReward> rewards = this.calculateRewards(enemies);

        // 3. Calcular experiencia
        final Integer expPointsTotal = this.calculateTotalExperience(enemies);

        // 4. Mapear respuesta
        return this.combatSceneDetailMapper.toSceneDetail(enemies, expPointsTotal, rewards);
    }

    /**
     * Orquesta la obtención de enemigos, inyección de skills y expansión por cantidad.
     */
    private List<EnemyCombatModel> findAndPrepareEnemies(final Long sceneId, final Integer difficulty) {

        final List<EnemyCombatModel> rawEnemies = this.combatTemplateRepository.findEnemiesWithStats(sceneId, difficulty);

        final Map<Long, List<SkillEnemyModel>> skillsMap = this.fetchAndGroupSkills(rawEnemies);

        return rawEnemies.stream()
                .peek(enemy -> enemy.setSkills(skillsMap.getOrDefault(enemy.getId(), new ArrayList<>())))
                .flatMap(this::expandByQuantity)
                .toList();
    }

    /**
     * Obtiene las skills de todos los enemigos y las agrupa por ID de enemigo.
     */
    private Map<Long, List<SkillEnemyModel>> fetchAndGroupSkills(final List<EnemyCombatModel> enemies) {

        final List<Long> uniqueIds = enemies.stream()
                .map(EnemyCombatModel::getId)
                .distinct()
                .toList();

        if (uniqueIds.isEmpty()) {
            return Collections.emptyMap();
        }

        return this.skillRepository.findSkillsByEnemyIds(uniqueIds).stream()
                .collect(groupingBy(
                        SkillEnemyModel::getOwnerEnemyId,
                        mapping(this::cloneSkillWithoutOwnerInfo,
                                toList())
                ));
    }

    /**
     * Extrae la lógica de recompensas llamando al servicio externo.
     */
    private List<LootReward> calculateRewards(final List<EnemyCombatModel> enemies) {

        final List<Long> enemyIds = enemies.stream()
                .map(EnemyCombatModel::getId)
                .toList();

        return this.lootService.calculateCombatLoot(enemyIds);
    }

    /**
     * Calcula la experiencia total.
     */
    private Integer calculateTotalExperience(final List<EnemyCombatModel> enemies) {

        return enemies.stream()
                .mapToInt(EnemyCombatModel::getExpPoints)
                .sum();
    }

    /**
     * Expande un enemigo según su cantidad usando copias ligeras.
     */
    private Stream<EnemyCombatModel> expandByQuantity(final EnemyCombatModel model) {

        if (model.getQuantity() <= 1) {
            return Stream.of(model);
        }
        return Collections.nCopies(model.getQuantity(), model).stream();
    }

    /**
     * Limpia el objeto Skill para que no lleve datos innecesarios (como el ownerId) dentro de la lista.
     */
    private SkillEnemyModel cloneSkillWithoutOwnerInfo(final SkillEnemyModel source) {

        return SkillEnemyModel.builder()
                .name(source.getName())
                .description(source.getDescription())
                .uses(source.getUses())
                .build();
    }

}
