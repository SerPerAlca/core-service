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
public class HeroSkillWeaponId {

    @Column(name = "WEAPON_TYPE_CODE", length = 4)
    private String weaponTypeCode;

    @Column(name = "HEROE_CODE", length = 4)
    private String heroeCode;
}
