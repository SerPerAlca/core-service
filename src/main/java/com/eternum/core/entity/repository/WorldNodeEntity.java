package com.eternum.core.entity.repository;

import com.eternum.core.entity.repository.id.WorldNodeId;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "WORLD_NODES")
public class WorldNodeEntity {

    @EmbeddedId
    private WorldNodeId id;
}
