package com.eternum.core.database.repository;

import com.eternum.core.entity.repository.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    @Query("SELECT p.productType FROM ProductEntity p WHERE p.id = :id")
    String findTypeById(@Param("id") Long id);
}
