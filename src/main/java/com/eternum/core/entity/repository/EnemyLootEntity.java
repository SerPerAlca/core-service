package com.eternum.core.entity.repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "ENEMIES_LOOT")
public class EnemyLootEntity {

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "ENEMY_ID", nullable = false)
    private Long enemyId;

    @Column(name = "PRODUCT_ID", nullable = false)
    private Long productId;

    @Column(name = "DROP_CHANCE")
    private BigDecimal dropChance;

    @Column(name = "QUANTITY")
    private Integer quantity;
}
