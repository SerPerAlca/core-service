package com.eternum.core.database.repository;

import com.eternum.core.entity.repository.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<ItemEntity, Long> {

}
