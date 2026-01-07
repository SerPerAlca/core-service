package com.eternum.core.entity.repository.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class HeroSkillArmorId {

    @Column(name = "ARMOR_TYPE_CODE", length = 4)
    private String armorTypeCode;

    @Column(name = "HEROE_CODE", length = 4)
    private String heroeCode;

}
