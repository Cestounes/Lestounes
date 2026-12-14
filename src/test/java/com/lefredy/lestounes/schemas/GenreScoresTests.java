package com.lefredy.lestounes.schemas;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GenreScoresTests {

    private final UUID id = UUID.randomUUID();

    @Test
    void newGenreScore_hasValues() {

        GenreScores genreScores = new GenreScores(id,"jazz", 5 );

        assertEquals(id, genreScores.getUserId());
        assertEquals("jazz",genreScores.getGenre());
        assertEquals(5, genreScores.getScore());

    }

}
