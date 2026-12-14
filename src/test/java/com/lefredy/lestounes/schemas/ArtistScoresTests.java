package com.lefredy.lestounes.schemas;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArtistScoresTests {

    private final UUID id = UUID.randomUUID();

    @Test
    void newArtistScore_hasValues() {

        ArtistScores artistScores = new ArtistScores(id,"Cedric-chan", -2 );

        assertEquals(id, artistScores.getUserId());
        assertEquals("Cedric-chan",artistScores.getArtist());
        assertEquals(-2, artistScores.getScore());

    }
}
