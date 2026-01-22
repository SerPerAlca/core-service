package com.eternum.core.domain.service;

import com.eternum.core.database.repository.*;
import com.eternum.core.domain.mapper.LootMapper;
import com.eternum.core.entity.repository.EnemyLootEntity;
import com.eternum.core.entity.repository.RarityLevelEntity;
import com.eternum.core.entity.response.LootReward;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

import static com.eternum.core.domain.constants.Constants.*;
import static java.util.Comparator.comparing;

@Service
@RequiredArgsConstructor
public class LootService {

    private final EnemyLootRepository lootRepository;
    private final ProductRepository productRepository;
    private final WeaponRepository weaponRepository;
    private final ArmorRepository armorRepository;
    private final ItemRepository itemRepository;
    private final RarityLevelRepository rarityLevelRepository;

    private final LootMapper lootMapper;

    public List<LootReward> calculateCombatLoot(final List<Long> enemyIds) {

        return enemyIds.stream()
                .map(this::tryGetSingleDropFromEnemy)
                .flatMap(Optional::stream)
                .map(this::getRewardDetails)
                .toList();
    }

    private Optional<EnemyLootEntity> tryGetSingleDropFromEnemy(final Long enemyId) {

        return this.lootRepository.findByEnemyId(enemyId).stream()
                .sorted(comparing(EnemyLootEntity::getDropChance))
                .filter(this::isDropSuccessful)
                .findFirst();
    }

    private LootReward getRewardDetails(final EnemyLootEntity loot) {

        final String type = this.productRepository.findTypeById(loot.getProductId());
        final int quantity = loot.getQuantity();
        final long productId = loot.getProductId();

        return switch (type) {

            case PRODUCT_TYPE_WEAPON -> this.weaponRepository.findById(productId)
                    .map(weapon -> {
                        final RarityLevelEntity rarity = this.getRarityOrThrow(weapon.getRarity());
                        return this.lootMapper.toReward(weapon, quantity, rarity);
                    })
                    .orElseThrow(() -> new EntityNotFoundException("Weapon not found: " + productId));

            case PRODUCT_TYPE_ARMOR -> this.armorRepository.findById(productId)
                    .map(armor -> {
                        final RarityLevelEntity rarity = this.getRarityOrThrow(armor.getRarity());
                        return this.lootMapper.toReward(armor, quantity, rarity);
                    })
                    .orElseThrow(() -> new EntityNotFoundException("Armor not found: " + productId));

            case PRODUCT_TYPE_ITEM -> this.itemRepository.findById(productId)
                    .map(item -> this.lootMapper.toReward(item, quantity))
                    .orElseThrow(() -> new EntityNotFoundException("Item not found: " + productId));

            default -> throw new IllegalArgumentException("Unknown product type: " + type);
        };
    }

    private boolean isDropSuccessful(final EnemyLootEntity loot) {

        final double roll = ThreadLocalRandom.current().nextDouble(0.0, 100.01);
        // Al usar <=, un dropChance de 100.00 siempre será mayor o igual al random
        return roll <= loot.getDropChance().doubleValue();
    }

    private RarityLevelEntity getRarityOrThrow(final String code) {
        return this.rarityLevelRepository.findById(code)
                .orElseThrow(() -> new EntityNotFoundException("Rarity not found: " + code));
    }
}
