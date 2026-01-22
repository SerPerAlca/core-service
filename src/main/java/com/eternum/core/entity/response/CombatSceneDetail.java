package com.eternum.core.entity.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class CombatSceneDetail {

    private List<EnemyDetail> enemies;

    private Integer expPointsTotal;

    private List<LootReward> rewards;

}
