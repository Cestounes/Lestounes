package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.config.WebConfiguration;
import com.lefredy.lestounes.dtos.user.PlaylistsDto;
import com.lefredy.lestounes.dtos.user.PlaylistsFilterDto;
import com.lefredy.lestounes.repository.MongoUserRepository;
import com.lefredy.lestounes.schemas.Playlists;
import com.lefredy.lestounes.schemas.User;
import com.lefredy.lestounes.service.PlaylistsService;
import com.lefredy.lestounes.service.UserService;
import com.lefredy.lestounes.utils.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.web.method.annotation.AuthenticationPrincipalArgumentResolver;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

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
    private static final String AUTH = "Bearer token";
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

    //to help with AuthentificationPrincipal without it, it doesnt work.
    @TestConfiguration
    static class PrincipalResolverConfig implements WebMvcConfigurer {
        @Override
        public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
            resolvers.add(new AuthenticationPrincipalArgumentResolver());
        }
    }

    @BeforeEach
    void logInAsGlad() {
        when(jwtUtil.extractUsername("token")).thenReturn("Glad");
        when(userService.getByUsername("Glad")).thenReturn(new User("Glad", "1234"));
    }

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
        when(playlistsService.getPlaylistsFiltered(any(PlaylistsFilterDto.class)))
                .thenReturn(List.of(playlist("Glad"), playlist("Roach")));

        mockMvc.perform(get(URL).header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(playlistsService).getPlaylistsFiltered(any(PlaylistsFilterDto.class));
    }

    @Test
    void getPlaylistById_returns200AndOnePlaylist() throws Exception {
        Playlists playlist = playlist("Glad");
        when(playlistsService.getPlaylistsById(playlist.getId())).thenReturn(playlist);

        mockMvc.perform(get(URL + "/" + playlist.getId()).header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Glad"));

        verify(playlistsService).getPlaylistsById(playlist.getId());
    }
    @Test
    void getPlaylistById_exposesOnlyTheOwnerId() throws Exception {
        Playlists playlist = playlist("Glad");
        User owner = new User("Roach", "secret-hash");
        playlist.setUser(owner);
        when(playlistsService.getPlaylistsById(playlist.getId())).thenReturn(playlist);

        mockMvc.perform(get(URL + "/" + playlist.getId()).header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(owner.getId().toString()))
                .andExpect(jsonPath("$.user").doesNotExist())
                .andExpect(jsonPath("$.password").doesNotExist());
    }
    @Test
    void postPlaylist_returns201AndTheCreatedPlaylistForUser() throws Exception {
        when(playlistsService.createPlaylist(any(PlaylistsDto.class), eq("Glad"))).thenReturn(playlist("Glad"));

        mockMvc.perform(post(URL + "/user")
                        .header("Authorization", AUTH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body("Glad")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Glad"));

        verify(playlistsService).createPlaylist(any(PlaylistsDto.class), eq("Glad"));
    }
    @Test
    void postPlaylist_returns400WhenTheNameIsMissing() throws Exception {
        mockMvc.perform(post(URL + "/user")
                        .header("Authorization", AUTH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "tracks": []
                                }
                                """))
                .andExpect(status().isBadRequest());

        verify(playlistsService, never()).createPlaylist(any(), any());
    }

    @Test
    void patchPlaylistById_returns200AndTheUpdatedPlaylistForUser() throws Exception {
        Playlists playlist = playlist("Roach");
        when(playlistsService.updatePlaylistById(eq(playlist.getId()), any(PlaylistsDto.class), eq("Glad")))
                .thenReturn(playlist);

        mockMvc.perform(patch(URL + "/user/" + playlist.getId())
                        .header("Authorization", AUTH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body("Roach")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Roach"));

        verify(playlistsService).updatePlaylistById(eq(playlist.getId()), any(PlaylistsDto.class), eq("Glad"));
    }
    @Test
    void patchPlaylistById_returns400WhenTheBodyIsInvalid() throws Exception {
        mockMvc.perform(patch(URL + "/user/" + UUID.randomUUID())
                        .header("Authorization", AUTH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());

        verify(playlistsService, never()).updatePlaylistById(any(), any(), any());
    }

    @Test
    void deletePlaylistById_returns204ForUser() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete(URL + "/user/" + id).header("Authorization", AUTH))
                .andExpect(status().isNoContent());

        verify(playlistsService).deletePlaylistsById(id, "Glad");
    }
    @Test
    void adminDeletePlaylistById_returns204() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete(URL + "/admin/" + id).header("Authorization", AUTH))
                .andExpect(status().isNoContent());

        verify(playlistsService).adminDeletePlaylistsById(id);
    }
    @Test
    void adminPatchPlaylistById_returns200AndTheUpdatedPlaylist() throws Exception {
        Playlists playlist = playlist("New name");
        when(playlistsService.adminUpdatePlaylistsById(eq(playlist.getId()), any(PlaylistsDto.class)))
                .thenReturn(playlist);

        mockMvc.perform(patch(URL + "/admin/" + playlist.getId())
                        .header("Authorization", AUTH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body("New name")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("New name"));

        verify(playlistsService).adminUpdatePlaylistsById(eq(playlist.getId()), any(PlaylistsDto.class));
    }
    @Test
    void getPlaylist_returns400WhenUpdatedSinceHasNoTime() throws Exception {
        mockMvc.perform(get(URL).header("Authorization", AUTH).param("updatedSince", "2026-11-27"))
                .andExpect(status().isBadRequest());

        verify(playlistsService, never()).getPlaylistsFiltered(any());
    }
}
