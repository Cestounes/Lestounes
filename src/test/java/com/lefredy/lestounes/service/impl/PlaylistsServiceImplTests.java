package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.user.PlaylistsDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.PlaylistsRepository;
import com.lefredy.lestounes.schemas.Playlists;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PlaylistsServiceImplTests {
    @Mock
    private PlaylistsRepository playlistsRepository;
    @InjectMocks
    private PlaylistsServiceImpl playlistsService;

    private PlaylistsDto dto(String name, List<UUID> tracks) {
        PlaylistsDto dto = new PlaylistsDto();
        dto.setName(name);
        dto.setTracks(tracks);
        return dto;
    }

    @Test
    void getPlaylist_returnsEveryPlaylist() {
        Playlists playlist = new Playlists(dto("Glad", List.of()));
        when(playlistsRepository.findAll()).thenReturn(List.of(playlist));

        assertEquals(List.of(playlist), playlistsService.getPlaylist());
        verify(playlistsRepository).findAll();
    }

    @Test
    void getPlaylistsById_throwsDocumentNotFound() {
        when(playlistsRepository.findById(any(UUID.class))).thenReturn(Optional.empty());

        assertThrows(DocumentNotFoundException.class, () -> playlistsService.getPlaylistsById(UUID.randomUUID()));
        verify(playlistsRepository).findById(any(UUID.class));
    }
    @Test
    void createPlaylist_savesNewPlaylistFromTheDto() {
        List<UUID> tracks = List.of(UUID.randomUUID(), UUID.randomUUID());
        when(playlistsRepository.save(any(Playlists.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Playlists created = playlistsService.createPlaylist(dto("Glad", tracks));

        ArgumentCaptor<Playlists> saved = ArgumentCaptor.forClass(Playlists.class);
        verify(playlistsRepository).save(saved.capture());
        assertSame(created, saved.getValue());
        assertNotNull(created.getId());
        assertEquals("Glad", created.getName());
        assertEquals(tracks, created.getTracks());
        assertFalse(created.getDeleted());
    }
    @Test
    void updatePlaylistById_throwsDocumentNotFoundAndSavesNothing() {
        when(playlistsRepository.findById(any(UUID.class))).thenReturn(Optional.empty());

        assertThrows(DocumentNotFoundException.class,
                () -> playlistsService.updatePlaylistById(UUID.randomUUID(), dto("Glad", List.of())));
        verify(playlistsRepository, never()).save(any());
    }

    @Test
    void deletePlaylists_deletesIfThePlaylistExists() {
        UUID id = UUID.randomUUID();
        when(playlistsRepository.existsById(id)).thenReturn(true);

        playlistsService.deletePlaylists(id);

        verify(playlistsRepository).deleteById(id);
    }

}
