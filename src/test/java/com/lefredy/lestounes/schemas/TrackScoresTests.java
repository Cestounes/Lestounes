package com.lefredy.lestounes.schemas;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TrackScoresTests {
    private final UUID id = UUID.randomUUID();
    private final UUID trackId = UUID.randomUUID();
    @Test
    void newTrackScore_hasValues() {

        TrackScores trackScores = new TrackScores(id,trackId, 0 );

        assertEquals(id, trackScores.getUserId());
        assertEquals(trackId,trackScores.getTrackId());
        assertEquals(0, trackScores.getScore());

    }
}
