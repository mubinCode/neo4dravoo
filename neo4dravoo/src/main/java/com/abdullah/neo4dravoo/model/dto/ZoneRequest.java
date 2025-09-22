package com.abdullah.neo4dravoo.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ZoneRequest {
    private String name;
    private String type;
    private List<List<Double>> polygon;
}
