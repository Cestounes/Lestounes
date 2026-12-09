package com.lefredy.lestounes.schemas;

import com.lefredy.lestounes.constants.eRequestTrackType;
import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class TrackRequestTests {

    @Test
    void constructor_copiesEveryFieldFromTheDto() {
        CreateTrackRequestDto dto = new CreateTrackRequestDto();
        dto.setType(eRequestTrackType.ALBUM);
        dto.setUrl("https://example.com/track.mp3");
        dto.setUseMusicnn(true);
        dto.setSetTitle("Come Together");
        dto.setSetArtists(List.of("Artist A", "Artist B"));
        dto.setSetAlbumArtist("Album Artist");
        dto.setSetDiscNumber(10);
        dto.setSetAlbum("Album Name");
        dto.setSetTrackNumber(7);
        dto.setSetGenres(List.of("Rock", "Pop"));
        dto.setSetYear((short) 1969);

        TrackRequest trackRequest = new TrackRequest(dto);

        assertNotNull(trackRequest.getId());
        assertEquals(eRequestTrackType.ALBUM, trackRequest.getType());
        assertEquals("https://example.com/track.mp3", trackRequest.getUrl());
        assertEquals(true, trackRequest.getUseMusicnn());
        assertEquals(Optional.of("Come Together"), trackRequest.getSetTitle());
        assertEquals(Optional.of(List.of("Artist A", "Artist B")), trackRequest.getSetArtists());
        assertEquals(Optional.of("Album Artist"), trackRequest.getSetAlbumArtist());
        assertEquals(Optional.of(10), trackRequest.getSetDiscNumber());
        assertEquals(Optional.of("Album Name"), trackRequest.getSetAlbum());
        assertEquals(Optional.of(7), trackRequest.getSetTrackNumber());
        assertEquals(Optional.of(List.of("Rock", "Pop")), trackRequest.getSetGenres());
        assertEquals(Optional.of((short) 1969), trackRequest.getSetYear());
    }
    @Test
    void empty_tryAllSet() {
        TrackRequest trackRequest = new TrackRequest();
        trackRequest.setId(UUID.randomUUID());
        trackRequest.setType(eRequestTrackType.ALBUM);
        trackRequest.setUrl("https://example.com/track.mp3");
        trackRequest.setUseMusicnn(true);
        trackRequest.setSetTitle("Come Together");
        trackRequest.setSetArtists(List.of("Artist A", "Artist B"));
        trackRequest.setSetAlbumArtist("Album Artist");
        trackRequest.setSetDiscNumber(10);
        trackRequest.setSetAlbum("Album Name");
        trackRequest.setSetTrackNumber(7);
        trackRequest.setSetGenres(List.of("Rock", "Pop"));
        trackRequest.setSetYear((short) 1969);

        assertNotNull(trackRequest.getId());
        assertEquals(eRequestTrackType.ALBUM, trackRequest.getType());
        assertEquals("https://example.com/track.mp3", trackRequest.getUrl());
        assertEquals(true, trackRequest.getUseMusicnn());
        assertEquals(Optional.of("Come Together"), trackRequest.getSetTitle());
        assertEquals(Optional.of(List.of("Artist A", "Artist B")), trackRequest.getSetArtists());
        assertEquals(Optional.of("Album Artist"), trackRequest.getSetAlbumArtist());
        assertEquals(Optional.of(10), trackRequest.getSetDiscNumber());
        assertEquals(Optional.of("Album Name"), trackRequest.getSetAlbum());
        assertEquals(Optional.of(7), trackRequest.getSetTrackNumber());
        assertEquals(Optional.of(List.of("Rock", "Pop")), trackRequest.getSetGenres());
        assertEquals(Optional.of((short) 1969), trackRequest.getSetYear());
    }

    @Test
    void constructor_leavesEveryFieldEmpty() {
        TrackRequest trackRequest = new TrackRequest();

        assertNull(trackRequest.getId());
        assertNull(trackRequest.getUrl());
        assertNull(trackRequest.getType());
        assertEquals(false, trackRequest.getUseMusicnn());
        assertEquals(Optional.empty(), trackRequest.getSetAlbum());
        assertEquals(Optional.empty(), trackRequest.getSetAlbumArtist());
        assertEquals(Optional.empty(), trackRequest.getSetDiscNumber());
        assertEquals(Optional.empty(), trackRequest.getSetTrackNumber());
        assertEquals(Optional.empty(), trackRequest.getSetYear());
        assertEquals(Optional.empty(), trackRequest.getSetGenres());
        assertEquals(Optional.empty(), trackRequest.getSetTitle());
        assertEquals(Optional.empty(), trackRequest.getSetArtists());
    }

    @Test
    void constructor_defaultsUseMusicnnToFalse() {
        CreateTrackRequestDto dto = new CreateTrackRequestDto();
        dto.setType(eRequestTrackType.SINGLE);
        dto.setUrl("https://example.com/a");

        assertEquals(false, new TrackRequest(dto).getUseMusicnn());
    }
}