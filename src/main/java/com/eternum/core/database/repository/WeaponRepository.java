package com.eternum.core.database.repository;

import com.eternum.core.entity.repository.WeaponEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeaponRepository extends JpaRepository<WeaponEntity, Long> {
    
}
