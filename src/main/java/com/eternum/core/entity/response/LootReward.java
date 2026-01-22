package com.eternum.core.entity.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class LootReward {

    private Long productId;

    private String productType; // "ARMA", "RMDR", "ITEM"

    private Integer quantity;

    private String name;

    private String description;

    private String rarityCode;

    private String rarityName;

    private String rarityColor;

    private String imagePath;

    private EquipmentStats stats;
}
