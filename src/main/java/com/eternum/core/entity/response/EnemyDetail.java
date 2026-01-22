package com.eternum.core.entity.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class EnemyDetail {

    private Long id;

    private String name;

    private String description;

    private Boolean isBoss;

    private Integer expPoints;

    private String imagePath;

    private StatsEnemy stats;

}
