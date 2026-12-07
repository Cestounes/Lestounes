package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.user.PlaylistsDto;
import com.lefredy.lestounes.dtos.user.PlaylistsFilterDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.PlaylistsRepository;
import com.lefredy.lestounes.schemas.Playlists;
import com.lefredy.lestounes.schemas.User;
import com.lefredy.lestounes.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.security.access.AccessDeniedException;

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
    @Mock
    private UserService userService;
    @Mock
    private MongoTemplate mongoTemplate;

    private PlaylistsDto dto(String name, List<UUID> tracks) {
        PlaylistsDto dto = new PlaylistsDto();
        dto.setName(name);
        dto.setTracks(tracks);
        return dto;
    }
    // Fake playlist with no owner
    private Playlists playlistWithoutOwner() {
        return new Playlists(dto("Old name", List.of()));
    }
    // Fake playlist with real owner
    private Playlists playlistOwnedBy(String username) {
        Playlists playlist = playlistWithoutOwner();
        playlist.setUser(new User(username, "password"));
        return playlist;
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
    void getPlaylistsById_returnsOnePlaylist() {
        Playlists playlist = new Playlists(dto("Glad", List.of()));
        when(playlistsRepository.findById(any(UUID.class))).thenReturn(Optional.of(playlist));

        assertEquals(playlist, playlistsService.getPlaylistsById(UUID.randomUUID()));
    }
    @Test
    void createPlaylist_savesNewPlaylistFromTheDtoToOwner() {
        User owner = new User("Roach", "1234");
        List<UUID> tracks = List.of(UUID.randomUUID());
        when(userService.getByUsername("Roach")).thenReturn(owner);
        when(playlistsRepository.save(any(Playlists.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Playlists created = playlistsService.createPlaylist(dto("Glad", tracks), "Roach");

        assertNotNull(created.getId());
        assertEquals("Glad", created.getName());
        assertEquals(tracks, created.getTracks());
        assertSame(owner, created.getUser());
        verify(playlistsRepository).save(created);
    }
    @Test
    void updatePlaylistById_throwsAccessDeniedWhenThePlaylistHasNoOwner() {
        Playlists existing = new Playlists(dto("Cedric", List.of()));
        when(playlistsRepository.findById(any(UUID.class))).thenReturn(Optional.of(existing));

        assertThrows(AccessDeniedException.class,
                () -> playlistsService.updatePlaylistById(existing.getId(), dto("Cedrik", List.of()), "Po"));
        verify(playlistsRepository, never()).save(any());
    }
    @Test
    void updatePlaylistById_otherUserIsDenied() {
        Playlists existing = playlistOwnedBy("Roach");
        when(playlistsRepository.findById(existing.getId())).thenReturn(Optional.of(existing));

        assertThrows(AccessDeniedException.class,
                () -> playlistsService.updatePlaylistById(existing.getId(), dto("New name", List.of()), "Glad"));
        verify(playlistsRepository, never()).save(any());
    }
    @Test
    void deletePlaylistsById_playlistWithoutOwnerIsDenied() {
        Playlists existing = playlistWithoutOwner();
        when(playlistsRepository.findById(existing.getId())).thenReturn(Optional.of(existing));

        assertThrows(AccessDeniedException.class,
                () -> playlistsService.deletePlaylistsById(existing.getId(), "Glad"));
        verify(playlistsRepository, never()).deleteById(any());
    }
    @Test
    void deletePlaylistsById_otherUserIsDenied() {
        Playlists existing = playlistOwnedBy("Roach");
        when(playlistsRepository.findById(existing.getId())).thenReturn(Optional.of(existing));

        assertThrows(AccessDeniedException.class,
                () -> playlistsService.deletePlaylistsById(existing.getId(), "Glad"));
        verify(playlistsRepository, never()).deleteById(any());
    }
    @Test
    void deletePlaylistsById_deletesIfThePlaylistExists() {
        when(playlistsRepository.findById(any(UUID.class))).thenReturn(Optional.empty());

        assertThrows(DocumentNotFoundException.class, () -> playlistsService.deletePlaylistsById(UUID.randomUUID(), "Cedrik"));
        verify(playlistsRepository, never()).deleteById(any());
    }
    @Test
    void adminUpdatePlaylistsById_throwsDocumentNotFoundAndSavesNothing() {
        when(playlistsRepository.findById(any(UUID.class))).thenReturn(Optional.empty());

        assertThrows(DocumentNotFoundException.class,
                () -> playlistsService.adminUpdatePlaylistsById(UUID.randomUUID(), dto("Cedric", List.of())));
        verify(playlistsRepository, never()).save(any());
    }
    @Test
    void adminDeletePlaylistById_deletesWhenThePlaylistExists() {
        UUID id = UUID.randomUUID();
        when(playlistsRepository.existsById(id)).thenReturn(true);

        playlistsService.adminDeletePlaylistsById(id);

        verify(playlistsRepository).deleteById(id);
    }

    @Test
    void adminDeletePlaylistById_throwsDocumentNotFoundWhenThePlaylistDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(playlistsRepository.existsById(id)).thenReturn(false);

        assertThrows(DocumentNotFoundException.class, () -> playlistsService.adminDeletePlaylistsById(id));
        verify(playlistsRepository, never()).deleteById(any());
    }
    @Test
    void getPlaylistsFiltered_returnsThePlaylistsFoundByMongo() {
        Playlists playlist = new Playlists(dto("Glad", List.of()));
        when(mongoTemplate.find(any(Query.class), eq(Playlists.class))).thenReturn(List.of(playlist));

        assertEquals(List.of(playlist), playlistsService.getPlaylistsFiltered(new PlaylistsFilterDto()));
    }

}
