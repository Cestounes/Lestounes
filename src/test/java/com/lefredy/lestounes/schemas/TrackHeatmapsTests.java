package com.lefredy.lestounes.schemas;

import org.junit.jupiter.api.Test;


import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TrackHeatmapsTests {

    private final UUID id = UUID.randomUUID();

    @Test
    void newHeatmap_hasValues() {

        TrackHeatmaps trackHeatmap = new TrackHeatmaps(id, 71736L, List.of(2,1,1,1,1,1,1), 72286L, 1.007677f);

        assertEquals(id, trackHeatmap.getId());
        assertEquals(71736L, trackHeatmap.getTrackLength());
        assertEquals(List.of(2,1,1,1,1,1,1), trackHeatmap.getValues());
        assertEquals(72286L, trackHeatmap.getPlayTime());
        assertEquals(1.007677f, trackHeatmap.getPlayRatio());
    }

}