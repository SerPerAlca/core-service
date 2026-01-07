package com.eternum.core.database.repository;

import com.eternum.core.entity.repository.HeroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HeroRepository extends JpaRepository<HeroEntity, String> {


}
