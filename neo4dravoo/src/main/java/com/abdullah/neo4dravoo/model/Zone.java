package com.abdullah.neo4dravoo.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.util.HashSet;
import java.util.Set;

@Node
@Getter
@Setter
public class Zone {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String type; // city, zone, etc.

    @Relationship(type = "COVERS", direction = Relationship.Direction.OUTGOING)
    private Set<HexCell> hexCells = new HashSet<>();
}

