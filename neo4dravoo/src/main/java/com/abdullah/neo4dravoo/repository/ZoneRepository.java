package com.abdullah.neo4dravoo.repository;

import com.abdullah.neo4dravoo.model.Zone;
import org.springframework.data.neo4j.repository.Neo4jRepository;

import java.util.Optional;

public interface ZoneRepository extends Neo4jRepository<Zone, Long> {

    Optional<Zone> findByName(String name);
}
