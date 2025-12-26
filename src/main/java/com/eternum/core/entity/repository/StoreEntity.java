package com.eternum.core.entity.repository;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "STORES")
public class StoreEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "LOCATION_ID", nullable = false)
    private Long locationId;

    @Column(name = "STORE_TYPE", nullable = false)
    private String storeType;

    @Column(name = "GOLD_LIMIT", nullable = false)
    private Integer goldLimit;
}
