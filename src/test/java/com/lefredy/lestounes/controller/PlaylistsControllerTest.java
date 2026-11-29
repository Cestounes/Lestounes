package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.config.WebConfiguration;
import com.lefredy.lestounes.dtos.user.PlaylistsDto;
import com.lefredy.lestounes.repository.MongoUserRepository;
import com.lefredy.lestounes.schemas.Playlists;
import com.lefredy.lestounes.service.PlaylistsService;
import com.lefredy.lestounes.service.UserService;
import com.lefredy.lestounes.utils.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PlaylistsController.class)
@Import(WebConfiguration.class)
public class PlaylistsControllerTest {


    private static final String URL = "/api/v1/library/playlist";

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    PlaylistsService playlistsService;

    @MockitoBean
    UserService userService;

    @MockitoBean
    MongoUserRepository mongoUserRepository;

    @MockitoBean
    JwtUtil jwtUtil;

    private String body(String name) {
        return """
                {
                    "name": "%s",
                    "tracks": ["%s"]
                }
                """.formatted(name, UUID.randomUUID());
    }
    private Playlists playlist(String name) {
        PlaylistsDto dto = new PlaylistsDto();
        dto.setName(name);
        dto.setTracks(List.of(UUID.randomUUID()));
        return new Playlists(dto);
    }

    @Test
    void getPlaylist_returns200AndAllPlaylists() throws Exception {
        when(playlistsService.getPlaylist()).thenReturn(List.of(playlist("Glad"), playlist("Chill")));

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(playlistsService).getPlaylist();
    }

    @Test
    void getPlaylistById_returns200AndOnePlaylist() throws Exception {
        Playlists playlist = playlist("Glad");
        when(playlistsService.getPlaylistsById(playlist.getId())).thenReturn(playlist);

        mockMvc.perform(get(URL + "/" + playlist.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Glad"));

        verify(playlistsService).getPlaylistsById(playlist.getId());
    }
    @Test
    void postPlaylist_returns201AndTheCreatedPlaylist() throws Exception {
        when(playlistsService.createPlaylist(any(PlaylistsDto.class))).thenReturn(playlist("Glad"));

        mockMvc.perform(post(URL + "/user/post")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body("Glad")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Glad"));

        verify(playlistsService).createPlaylist(any(PlaylistsDto.class));
    }
    @Test
    void patchPlaylistById_returns200AndTheUpdatedPlaylist() throws Exception {
        Playlists playlist = playlist("Roach");
        when(playlistsService.updatePlaylistById(eq(playlist.getId()), any(PlaylistsDto.class))).thenReturn(playlist);

        mockMvc.perform(patch(URL + "/user/" + playlist.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body("Roach")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Roach"));

        verify(playlistsService).updatePlaylistById(eq(playlist.getId()), any(PlaylistsDto.class));
    }

    @Test
    void deletePlaylistById_returns204() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete(URL + "/user/delete/" + id))
                .andExpect(status().isNoContent());

        verify(playlistsService).deletePlaylists(id);
    }
    @Test
    void adminDeletePlaylistById_returns204() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete(URL + "/admin/delete/" + id))
                .andExpect(status().isNoContent());

        verify(playlistsService).deletePlaylists(id);
    }
    @Test
    void adminPatchPlaylistById_returns200AndTheUpdatedPlaylist() throws Exception {
        Playlists playlist = playlist("Glad");
        when(playlistsService.updatePlaylistById(eq(playlist.getId()), any(PlaylistsDto.class))).thenReturn(playlist);

        mockMvc.perform(patch(URL + "/admin/update/" + playlist.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body("Glad")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Glad"));

        verify(playlistsService).updatePlaylistById(eq(playlist.getId()), any(PlaylistsDto.class));
    }
}
