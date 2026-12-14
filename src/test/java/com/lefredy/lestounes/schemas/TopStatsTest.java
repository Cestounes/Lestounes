package com.lefredy.lestounes.schemas;

import com.lefredy.lestounes.schemas.fields.Album;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TopStatsTest {
    @Test
    void getAndSet_tryAll() {
        UUID id = UUID.randomUUID();
        List<Album> albums = List.of(new Album("s", "s"));
        List<String> artists = List.of("a");
        List<String> genres = List.of("f");
        List<Tracks> tracks = List.of(new Tracks());
        Date timestamp = new Date();
        TopStats topStats = new TopStats();
        topStats.setId(id);
        topStats.setTop10Albums(albums);
        topStats.setTop10Artist(artists);
        topStats.setTop10Genre(genres);
        topStats.setTimestamp(timestamp);
        topStats.setTop10Tracks(tracks);
        assertEquals(id,topStats.getId());
        assertEquals(albums, topStats.getTop10Albums());
        assertEquals(artists, topStats.getTop10Artist());
        assertEquals(genres, topStats.getTop10Genre());
        assertEquals(timestamp, topStats.getTimestamp());
        assertEquals(tracks, topStats.getTop10Tracks());
    }
}