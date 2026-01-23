package com.eternum.core.entity.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SkillEnemyModel {

    private String name;

    private String description;

    private Integer uses;

    private Long ownerEnemyId;
}
