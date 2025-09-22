package com.abdullah.neo4dravoo;

import com.abdullah.neo4dravoo.repository.HexCellRepository;
import com.abdullah.neo4dravoo.repository.ZoneRepository;
import com.uber.h3core.H3Core;
import com.uber.h3core.util.GeoCoord;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class TestRunner implements CommandLineRunner {

    private final H3Core h3;

    public TestRunner(HexCellRepository hexRepo, ZoneRepository zoneRepository) throws IOException {
        this.h3 = H3Core.newInstance();
    }
    @Override
    public void run(String... args) throws Exception {
        List<GeoCoord> geoPolygon = new ArrayList<>(List.of(
                new GeoCoord(23.900558, 90.403698),
                new GeoCoord(23.906880, 90.388361),
                new GeoCoord(23.913902, 90.395379),
                new GeoCoord(23.903031, 90.406658)
        ));

        // Reverse for CCW winding
        Collections.reverse(geoPolygon);

        // Ensure closed
        geoPolygon.add(geoPolygon.get(0));

        // Wrap in outer loop list
        List<GeoCoord> loops = geoPolygon;

        System.out.println("Polygon:");
        geoPolygon.forEach(c -> System.out.println(c.lat + ", " + c.lng));

        int resolution = 6;

        // ✅ Correct call: wrap outer loop in list
        List<Long> hexes = h3.polyfill(loops, List.of(), resolution);

        System.out.println("Hex count: " + hexes.size());

        hexes.stream().limit(5).forEach(h -> System.out.println(h3.h3ToString(h)));
    }

}
