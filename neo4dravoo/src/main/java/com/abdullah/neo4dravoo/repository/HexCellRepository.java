package com.abdullah.neo4dravoo.repository;

import com.abdullah.neo4dravoo.model.HexCell;
import org.springframework.data.neo4j.repository.Neo4jRepository;

public interface HexCellRepository extends Neo4jRepository<HexCell, String> {
}
