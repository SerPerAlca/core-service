package com.eternum.core.entity.repository.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class WorldNodeId {

    @Column(name="NODE_ID")
    private Long nodeId;

    @Column(name="LOCATION_ID")
    private Long locationId;
}
