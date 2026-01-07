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
public class HeroResponse {

    private String code;
    private String name;
    private String alias;
    private String description;
    private String portraitImageUrl;
    private String specieDescription;
    private BaseStatsResponse baseStats;
    private List<WeaponsTypeResponse> weaponsTypes;

}
