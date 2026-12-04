package com.lefredy.lestounes.schemas;


import com.lefredy.lestounes.constants.eRequestTrackType;
import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CreateTrackRequestTests {

    @Test
    void constructor_copiesEveryFieldFromTheDto() {

        CreateTrackRequestDto dto = new CreateTrackRequestDto();
        dto.setType(EnumSet.allOf(eRequestTrackType.class));
        dto.setUrl("https://example.com/track.mp3");
        dto.setUseMusicnn(true);
        dto.setSetTitle(Optional.of("Come Together"));
        dto.setSetArtists(Optional.of(List.of("Artist A", "Artist B")));
        dto.setSetAlbumArtist(Optional.of("Album Artist"));
        dto.setSetAlbum(Optional.of("Album Name"));
        dto.setSetTrackNumber(Optional.of(7));
        dto.setSetGenres(Optional.of(List.of("Rock", "Pop")));
        dto.setSetYear(Optional.of((short) 1969));

        // Act
        CreateTrackRequest trackRequest = new CreateTrackRequest(dto);


        assertNotNull(trackRequest.getId());
        assertEquals(EnumSet.allOf(eRequestTrackType.class), trackRequest.getType());
        assertEquals("https://example.com/track.mp3", trackRequest.getUrl());
        assertEquals(true, trackRequest.getUseMusicnn());
        assertEquals(Optional.of("Come Together"), trackRequest.getSetTitle());
        assertEquals(Optional.of(List.of("Artist A", "Artist B")), trackRequest.getSetArtists());
        assertEquals(Optional.of("Album Artist"), trackRequest.getSetAlbumArtist());
        assertEquals(Optional.of("Album Name"), trackRequest.getSetAlbum());
        assertEquals(Optional.of(7), trackRequest.getSetTrackNumber());
        assertEquals(Optional.of(List.of("Rock", "Pop")), trackRequest.getSetGenres());
        assertEquals(Optional.of((short) 1969), trackRequest.getSetYear());
    }
    @Test
    void constructor_leavesEveryFieldEmpty(){
        CreateTrackRequest trackRequest = new CreateTrackRequest();

        assertNull(trackRequest.getId());
        assertNull(trackRequest.getUrl());
        assertNull(trackRequest.getType());
        assertEquals(Optional.empty(),trackRequest.getSetAlbum());
        assertEquals(Optional.empty(),trackRequest.getSetAlbumArtist());
        assertEquals(Optional.empty(),trackRequest.getSetTrackNumber());
        assertEquals(Optional.empty(),trackRequest.getSetYear());
        assertEquals(Optional.empty(),trackRequest.getSetGenres());
        assertEquals(Optional.empty(),trackRequest.getSetTitle());
        assertEquals(Optional.empty(),trackRequest.getSetArtists());
        assertNull(trackRequest.getUseMusicnn());

    }
}
