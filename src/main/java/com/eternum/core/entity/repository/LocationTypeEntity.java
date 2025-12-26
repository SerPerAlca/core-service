package com.eternum.core.entity.repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "LOCATIONS_TYPE")
public class LocationTypeEntity {

    @Id
    @Column(name = "CODE")
    private String code;

    @Column(name = "DESCRIPTION", nullable = false)
    private String description;
}