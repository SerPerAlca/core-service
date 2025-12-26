package com.eternum.core.entity.repository.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class SkillHeroId implements Serializable {

    @Column(name = "SKILL_ID")
    private Long skillId;

    @Column(name = "HEROE_CODE")
    private String heroeCode;
}
