package com.abdullah.neo4dravoo.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.neo4j.core.schema.*;

@Node
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HexCell {
    @Id
    private String index; // H3 index

    private int resolution;

//    public HexCell() {}
//    public HexCell(String index, int resolution) {
//        this.index = index;
//        this.resolution = resolution;
//    }

    // Getters and setters
}
