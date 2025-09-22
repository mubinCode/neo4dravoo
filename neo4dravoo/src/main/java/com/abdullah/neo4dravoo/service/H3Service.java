package com.abdullah.neo4dravoo.service;

import com.abdullah.neo4dravoo.model.HexCell;
import com.abdullah.neo4dravoo.model.Zone;
import com.abdullah.neo4dravoo.repository.HexCellRepository;
import com.abdullah.neo4dravoo.repository.ZoneRepository;
import com.uber.h3core.H3Core;
import com.uber.h3core.util.GeoCoord;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class H3Service {

    private final H3Core h3;
    private final HexCellRepository hexRepo;
    private final ZoneRepository zoneRepository;

    public H3Service(HexCellRepository hexRepo, ZoneRepository zoneRepository) throws IOException {
        this.h3 = H3Core.newInstance();
        this.hexRepo = hexRepo;
        this.zoneRepository = zoneRepository;
    }

    public HexCell createHexFromLatLon(double lat, double lon, int resolution) {
        String index = h3.geoToH3Address(lat, lon, resolution);
        HexCell hex = new HexCell(index, resolution);
        return hexRepo.save(hex);
    }
    public Zone createAreaFromPolygon(String name, String type, List<List<Double>> polygon, int resolution) {
        List<GeoCoord> geoPolygon = polygon.stream()
                .map(coord -> new GeoCoord(coord.get(0), coord.get(1)))  // [lat, lon] → GeoCoord(lat, lon)
                .toList();

// Reverse for counter-clockwise winding (optional)
        geoPolygon = new ArrayList<>(geoPolygon);
        Collections.reverse(geoPolygon);

// Close polygon if not already
        if (!geoPolygon.get(0).equals(geoPolygon.get(geoPolygon.size() - 1))) {
            geoPolygon.add(geoPolygon.get(0));
        }

// Polyfill
        resolution = 7;
        List<Long> longIndexes = h3.polyfill(geoPolygon, List.of(), resolution);
        List<String> h3Indexes = longIndexes.stream()
                .map(h3::h3ToString)
                .toList();

        System.out.println("Hex count: " + h3Indexes.size());



//        return zoneRepository.save(area);
        return new Zone();
    }
}
