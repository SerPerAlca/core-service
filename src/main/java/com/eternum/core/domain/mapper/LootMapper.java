package com.eternum.core.domain.mapper;

import com.eternum.core.entity.repository.ArmorEntity;
import com.eternum.core.entity.repository.ItemEntity;
import com.eternum.core.entity.repository.RarityLevelEntity;
import com.eternum.core.entity.repository.WeaponEntity;
import com.eternum.core.entity.response.EquipmentStats;
import com.eternum.core.entity.response.LootReward;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import static com.eternum.core.domain.constants.Constants.*;

@Mapper(componentModel = "spring")
public interface LootMapper {

    // ---------------------------------------------------------
    // 1. Mapeo de ARMAS (WeaponEntity -> LootReward)
    // ---------------------------------------------------------
    @Mapping(target = "productType", constant = PRODUCT_TYPE_WEAPON)
    @Mapping(target = "quantity", source = "qty")
    @Mapping(target = "productId", source = "weapon.id")
    @Mapping(target = "imagePath", source = "weapon.imagePath")
    @Mapping(target = "stats", source = "weapon", qualifiedByName = "mapWeaponStats")
    @Mapping(target = "rarityCode", source = "weapon.rarity")
    @Mapping(target = "rarityName", source = "rarity.description") // Aquí mapeamos el nombre
    @Mapping(target = "rarityColor", source = "rarity.colorHex")
    @Mapping(target = "description", source = "weapon.description")
    LootReward toReward(WeaponEntity weapon, Integer qty, RarityLevelEntity rarity);

    // ---------------------------------------------------------
    // 2. Mapeo de ARMADURAS (ArmorEntity -> LootReward)
    // ---------------------------------------------------------
    @Mapping(target = "productType", constant = PRODUCT_TYPE_ARMOR)
    @Mapping(target = "quantity", source = "qty")
    @Mapping(target = "productId", source = "armor.id")
    @Mapping(target = "imagePath", source = "armor.imagePath")
    @Mapping(target = "rarityCode", source = "armor.rarity")
    @Mapping(target = "rarityName", source = "rarity.description")
    @Mapping(target = "rarityColor", source = "rarity.colorHex")
    @Mapping(target = "stats", source = "armor", qualifiedByName = "mapArmorStats")
    @Mapping(target = "description", source = "armor.description")
    LootReward toReward(ArmorEntity armor, Integer qty, RarityLevelEntity rarity);

    // ---------------------------------------------------------
    // 3. Mapeo de ITEMS (ItemEntity -> LootReward)
    // ---------------------------------------------------------
    @Mapping(target = "productType", constant = PRODUCT_TYPE_ITEM)
    @Mapping(target = "quantity", source = "qty")
    @Mapping(target = "productId", source = "item.id")
    @Mapping(target = "imagePath", source = "item.imagePath")
    @Mapping(target = "stats", ignore = true) // Items no tienen stats de equipo
    @Mapping(target = "rarityCode", ignore = true)
    @Mapping(target = "rarityName", ignore = true)
    @Mapping(target = "rarityColor", ignore = true)
    @Mapping(target = "description", source = "item.description")
    LootReward toReward(ItemEntity item, Integer qty);

    // ---------------------------------------------------------
    // LÓGICA DE STATS
    // ---------------------------------------------------------

    @Named("mapWeaponStats")
    @Mapping(target = "physicalAttack", source = "physicalAttack")
    @Mapping(target = "magicAttack", source = "magicAttack")
    @Mapping(target = "weaponType", source = "weaponTypeCode")
    @Mapping(target = "weight", source = "weight")
    @Mapping(target = "unlockLevel", source = "unlockLevel")
    @Mapping(target = "specialCondition", source = "specialCondition")
    // Ignoramos campos exclusivos de armadura
    @Mapping(target = "physicalDefense", ignore = true)
    @Mapping(target = "magicDefense", ignore = true)
    @Mapping(target = "armorType", ignore = true)
    EquipmentStats mapWeaponStats(WeaponEntity weapon);

    @Named("mapArmorStats")
    @Mapping(target = "physicalDefense", source = "physicalDefense")
    @Mapping(target = "magicDefense", source = "magicDefense")
    @Mapping(target = "armorType", source = "armorType")
    @Mapping(target = "weight", source = "weight")
    @Mapping(target = "unlockLevel", source = "unlockLevel")
    @Mapping(target = "specialCondition", source = "specialCondition")
    // Ignoramos campos exclusivos de arma
    @Mapping(target = "physicalAttack", ignore = true)
    @Mapping(target = "magicAttack", ignore = true)
    @Mapping(target = "weaponType", ignore = true)
    EquipmentStats mapArmorStats(ArmorEntity armor);
}
