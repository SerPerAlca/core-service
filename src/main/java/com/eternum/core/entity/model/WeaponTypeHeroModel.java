package com.eternum.core.entity.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class WeaponTypeHeroModel {

    private String code;
    private String description;
    private String heroCode;
}
