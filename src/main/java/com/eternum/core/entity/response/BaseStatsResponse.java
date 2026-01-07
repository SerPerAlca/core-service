package com.eternum.core.entity.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class BaseStatsResponse {

    private Integer physicalAttack;
    private Integer magicAttack;
    private Integer evasion;
    private Integer mana;
    private Integer vitality;
    private Integer physicalDefense;
    private Integer magicDefense;
    private Integer movement;

}
