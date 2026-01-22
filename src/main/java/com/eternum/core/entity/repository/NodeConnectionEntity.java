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
@Table(name = "NODES_CONNECTIONS")
public class NodeConnectionEntity {

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "UP_NODE_ID")
    private Long upNodeId;

    @Column(name = "UP_DISTANCE")
    private Integer upDistance;

    @Column(name = "RIGHT_NODE_ID")
    private Long rightNodeId;

    @Column(name = "RIGHT_DISTANCE")
    private Integer rightDistance;

    @Column(name = "DOWN_NODE_ID")
    private Long downNodeId;

    @Column(name = "DOWN_DISTANCE")
    private Integer downDistance;

    @Column(name = "LEFT_NODE_ID")
    private Long leftNodeId;

    @Column(name = "LEFT_DISTANCE")
    private Integer leftDistance;

}

