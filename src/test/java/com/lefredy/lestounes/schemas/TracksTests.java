package com.lefredy.lestounes.schemas;
import com.lefredy.lestounes.dtos.user.TracksDto;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class TracksTests {
    @Test
    void constructor_copiesEveryFieldFromTheDto() {
        Date date = new Date();
        TracksDto dto = new TracksDto();
        dto.setPath("Glad/Single/Roach.mp3");
        dto.setTitle("Roach");
        dto.setLength(180L);
        dto.setArtists(List.of("Glad"));
        dto.setAlbum("Single");
        dto.setAlbumArtist("Glad");
        dto.setComposer("Glad");
        dto.setDate(date);
        dto.setGenres(List.of("jazz"));
        dto.setTrackNumber(3);
        dto.setDiscNumber(1);
        dto.setComment("nice");

        Tracks track = new Tracks(dto);

        assertNotNull(track.getId());
        assertEquals("Glad/Single/Roach.mp3", track.getPath());
        assertEquals("Roach", track.getTitle());
        assertEquals(180L, track.getLength());
        assertEquals(List.of("Glad"), track.getArtists());
        assertEquals("Single", track.getAlbum());
        assertEquals("Glad", track.getAlbumArtist());
        assertEquals("Glad", track.getComposer());
        assertEquals(date, track.getDate());
        assertEquals(List.of("jazz"), track.getGenres());
        assertEquals(3, track.getTrackNumber());
        assertEquals(1, track.getDiscNumber());
        assertEquals("nice", track.getComment());
        assertNotNull(track.getUpdatedAt());
        assertFalse(track.getDeleted());
    }
    @Test
    void empty_tryAllSet(){
        Date dateNow = Date.from(Instant.now());
        Tracks track = new Tracks();
        track.setPath("Glad/Single/Roach.mp3");
        track.setTitle("Roach");
        track.setLength(180L);
        track.setArtists(List.of("Glad"));
        track.setAlbum("Single");
        track.setAlbumArtist("Glad");
        track.setComposer("Glad");
        track.setDate(dateNow);
        track.setGenres(List.of("jazz"));
        track.setTrackNumber(3);
        track.setDiscNumber(1);
        track.setComment("nice");
        track.setUpdatedAt(dateNow);
        track.setDeleted(false);
        assertEquals("Glad/Single/Roach.mp3", track.getPath());
        assertEquals("Roach", track.getTitle());
        assertEquals(180L, track.getLength());
        assertEquals(List.of("Glad"), track.getArtists());
        assertEquals("Single", track.getAlbum());
        assertEquals("Glad", track.getAlbumArtist());
        assertEquals("Glad", track.getComposer());
        assertEquals(dateNow, track.getDate());
        assertEquals(List.of("jazz"), track.getGenres());
        assertEquals(3, track.getTrackNumber());
        assertEquals(1, track.getDiscNumber());
        assertEquals("nice", track.getComment());
        assertEquals(dateNow, track.getUpdatedAt());
        assertFalse(track.getDeleted());    }
    @Test
    void constructor_missingTrackAndDiscNumber_defaultsToZero() {
        TracksDto dto = new TracksDto();
        dto.setPath("song.mp3");

        Tracks track = new Tracks(dto);

        assertEquals(0, track.getTrackNumber());
        assertEquals(0, track.getDiscNumber());
    }
}
