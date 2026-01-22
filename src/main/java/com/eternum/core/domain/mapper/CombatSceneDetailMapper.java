package com.eternum.core.domain.mapper;

import com.eternum.core.entity.model.EnemyCombatModel;
import com.eternum.core.entity.response.CombatSceneDetail;
import com.eternum.core.entity.response.EnemyDetail;
import com.eternum.core.entity.response.LootReward;
import com.eternum.core.entity.response.StatsEnemy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CombatSceneDetailMapper {

    @Mapping(target = "enemies", source = "models")
    @Mapping(target = "expPointsTotal", source = "expPointsTotal")
    @Mapping(target = "rewards", source = "rewards")
    CombatSceneDetail toSceneDetail(List<EnemyCombatModel> models,
                                    Integer expPointsTotal,
                                    List<LootReward> rewards);

    @Mapping(target = "stats", source = "model")
    EnemyDetail toEnemyDetail(EnemyCombatModel model);

    StatsEnemy toStats(EnemyCombatModel model);
}
