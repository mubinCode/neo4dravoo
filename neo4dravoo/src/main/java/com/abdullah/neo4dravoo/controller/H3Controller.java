package com.abdullah.neo4dravoo.controller;

import com.abdullah.neo4dravoo.model.HexCell;
import com.abdullah.neo4dravoo.model.Zone;
import com.abdullah.neo4dravoo.model.dto.ZoneRequest;
import com.abdullah.neo4dravoo.service.H3Service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/geo")
public class H3Controller {

    private final H3Service h3Service;

    public H3Controller(H3Service h3Service) {
        this.h3Service = h3Service;
    }

    @PostMapping("/encode")
    public HexCell encodeLocation(@RequestParam double lat, @RequestParam double lon) {
        return h3Service.createHexFromLatLon(lat, lon, 9);
    }
    @PostMapping("/static")
    public ResponseEntity<Zone> createStaticArea(@RequestBody ZoneRequest req) {
        Zone area = h3Service.createAreaFromPolygon(
                req.getName(), req.getType(), req.getPolygon(), 9);
        return ResponseEntity.ok(area);
    }
}
