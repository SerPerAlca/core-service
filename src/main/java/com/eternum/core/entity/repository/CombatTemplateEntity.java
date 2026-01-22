package com.eternum.core.entity.repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "COMBAT_TEMPLATES")
public class CombatTemplateEntity {

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "SCENE_ID")
    private Long sceneId;

    @Column(name = "DIFFICULTY_LEVEL")
    private Integer difficultyLevel;
}
