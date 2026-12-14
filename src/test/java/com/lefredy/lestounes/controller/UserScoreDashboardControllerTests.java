package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.config.WebConfiguration;
import com.lefredy.lestounes.dtos.scores.ArtistScoresDto;
import com.lefredy.lestounes.dtos.scores.GenreScoresDto;
import com.lefredy.lestounes.dtos.scores.TrackScoresDto;
import com.lefredy.lestounes.repository.MongoUserRepository;
import com.lefredy.lestounes.schemas.User;
import com.lefredy.lestounes.service.UserScoreDashboardService;
import com.lefredy.lestounes.service.UserService;
import com.lefredy.lestounes.utils.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.web.method.annotation.AuthenticationPrincipalArgumentResolver;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserScoreDashboardController.class)
@Import(WebConfiguration.class)
public class UserScoreDashboardControllerTests {

    private static final String URL = "/api/v1/metrics/dashboard/score";
    private static final String AUTH = "Bearer token";

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    UserScoreDashboardService userScoreDashboardService;

    @MockitoBean
    UserService userService;

    @MockitoBean
    MongoUserRepository mongoUserRepository;

    @MockitoBean
    JwtUtil jwtUtil;

    @TestConfiguration
    static class PrincipalResolverConfig implements WebMvcConfigurer {
        @Override
        public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
            resolvers.add(new AuthenticationPrincipalArgumentResolver());
        }
    }

    private final User glad = new User("Glad", "1234");

    @BeforeEach
    void logInAsGlad() {
        when(jwtUtil.extractUsername("token")).thenReturn("Glad");
        when(userService.getByUsername("Glad")).thenReturn(glad);
    }

    @Test
    void getTrackScores_returns200AndTheSumsOfEveryUser() throws Exception {

        UUID track = UUID.randomUUID();
        when(userScoreDashboardService.getUserTrackScores())
                .thenReturn(List.of(new TrackScoresDto(track, 7), new TrackScoresDto(UUID.randomUUID(), -2)));

        mockMvc.perform(get(URL + "/by-track").header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].trackId").value(track.toString()))
                .andExpect(jsonPath("$[0].score").value(7));

        verify(userScoreDashboardService).getUserTrackScores();
    }

    @Test
    void getMyTrackScores_returns200AndTheScoresOfTheLoggedInUser() throws Exception {

        UUID track = UUID.randomUUID();
        when(userScoreDashboardService.getUserTrackScoresById(glad.getId()))
                .thenReturn(List.of(new TrackScoresDto(track, 5)));

        mockMvc.perform(get(URL + "/by-track/me").header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].trackId").value(track.toString()))
                .andExpect(jsonPath("$[0].score").value(5));

        verify(userScoreDashboardService).getUserTrackScoresById(glad.getId());
    }

    @Test
    void getTrackScoresOfUser_returns200AndTheScoresOfThisUser() throws Exception {

        UUID userId = UUID.randomUUID();
        UUID track = UUID.randomUUID();
        when(userScoreDashboardService.getUserTrackScoresById(userId))
                .thenReturn(List.of(new TrackScoresDto(track, -1)));

        mockMvc.perform(get(URL + "/admin/by-track/" + userId).header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].trackId").value(track.toString()))
                .andExpect(jsonPath("$[0].score").value(-1));

        verify(userScoreDashboardService).getUserTrackScoresById(userId);
    }

    @Test
    void getGenreScores_returns200AndTheSumsOfEveryUser() throws Exception {
        // Arrange
        when(userScoreDashboardService.getUserGenreScores())
                .thenReturn(List.of(new GenreScoresDto("JAZZ", 5), new GenreScoresDto("ROCK", 1)));

        mockMvc.perform(get(URL + "/by-genre").header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].genre").value("JAZZ"))
                .andExpect(jsonPath("$[0].score").value(5));

        verify(userScoreDashboardService).getUserGenreScores();
    }

    @Test
    void getMyGenreScores_returns200AndTheScoresOfTheLoggedInUser() throws Exception {

        when(userScoreDashboardService.getUserGenreScoresById(glad.getId()))
                .thenReturn(List.of(new GenreScoresDto("JAZZ", 3)));

        mockMvc.perform(get(URL + "/by-genre/me").header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].genre").value("JAZZ"))
                .andExpect(jsonPath("$[0].score").value(3));

        verify(userScoreDashboardService).getUserGenreScoresById(glad.getId());
    }

    @Test
    void getGenreScoresOfUser_returns200AndTheScoresOfThisUser() throws Exception {

        UUID userId = UUID.randomUUID();
        when(userScoreDashboardService.getUserGenreScoresById(userId))
                .thenReturn(List.of(new GenreScoresDto("ROCK", -2)));

        mockMvc.perform(get(URL + "/admin/by-genre/" + userId).header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].genre").value("ROCK"))
                .andExpect(jsonPath("$[0].score").value(-2));

        verify(userScoreDashboardService).getUserGenreScoresById(userId);
    }

    @Test
    void getArtistScores_returns200AndTheSumsOfEveryUser() throws Exception {

        when(userScoreDashboardService.getUserArtistScores())
                .thenReturn(List.of(new ArtistScoresDto("Glad", 12), new ArtistScoresDto("Roach", -3)));

        mockMvc.perform(get(URL + "/by-artist").header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].artist").value("Glad"))
                .andExpect(jsonPath("$[0].score").value(12));

        verify(userScoreDashboardService).getUserArtistScores();
    }

    @Test
    void getMyArtistScores_returns200AndTheScoresOfTheLoggedInUser() throws Exception {

        when(userScoreDashboardService.getUserArtistScoresById(glad.getId()))
                .thenReturn(List.of(new ArtistScoresDto("Roach", 8)));

        mockMvc.perform(get(URL + "/by-artist/me").header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].artist").value("Roach"))
                .andExpect(jsonPath("$[0].score").value(8));

        verify(userScoreDashboardService).getUserArtistScoresById(glad.getId());
    }

    @Test
    void getArtistScoresOfUser_returns200AndTheScoresOfThisUser() throws Exception {
        // Arrange
        UUID userId = UUID.randomUUID();
        when(userScoreDashboardService.getUserArtistScoresById(userId))
                .thenReturn(List.of(new ArtistScoresDto("Cedric-chan", -2)));

        mockMvc.perform(get(URL + "/admin/by-artist/" + userId).header("Authorization", AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].artist").value("Cedric-chan"))
                .andExpect(jsonPath("$[0].score").value(-2));

        verify(userScoreDashboardService).getUserArtistScoresById(userId);
    }
}