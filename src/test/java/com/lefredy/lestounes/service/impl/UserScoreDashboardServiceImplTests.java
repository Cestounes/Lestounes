package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.scores.ArtistScoresDto;
import com.lefredy.lestounes.dtos.scores.GenreScoresDto;
import com.lefredy.lestounes.dtos.scores.TrackScoresDto;
import com.lefredy.lestounes.repository.ArtistScoresRepository;
import com.lefredy.lestounes.repository.GenreScoresRepository;
import com.lefredy.lestounes.repository.TrackScoresRepository;
import com.lefredy.lestounes.schemas.ArtistScores;
import com.lefredy.lestounes.schemas.GenreScores;
import com.lefredy.lestounes.schemas.TrackScores;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserScoreDashboardServiceImplTests {

    @Mock
    private TrackScoresRepository trackScoresRepository;
    @Mock
    private GenreScoresRepository genreScoresRepository;
    @Mock
    private ArtistScoresRepository artistScoresRepository;
    @InjectMocks
    private UserScoreDashboardServiceImpl userScoreDashboardService;

    private final UUID userId = UUID.randomUUID();

    // ---------- Tracks ----------

    @Test
    void getUserTrackScores_returnsTheSumsOfEveryUser() {

        List<TrackScoresDto> sums = List.of(
                new TrackScoresDto(UUID.randomUUID(), 7),
                new TrackScoresDto(UUID.randomUUID(), -2));
        when(trackScoresRepository.sumScoresByTrack()).thenReturn(sums);

        List<TrackScoresDto> result = userScoreDashboardService.getUserTrackScores();

        assertEquals(sums, result);
        verify(trackScoresRepository).sumScoresByTrack();
    }

    @Test
    void getUserTrackScoresById_returnsEveryTrackScoreOfThisUserAsDtos() {
        // Arrange
        UUID trackA = UUID.randomUUID();
        UUID trackB = UUID.randomUUID();
        when(trackScoresRepository.findByUserId(userId)).thenReturn(List.of(
                new TrackScores(userId, trackA, 5),
                new TrackScores(userId, trackB, -1)));

        List<TrackScoresDto> result = userScoreDashboardService.getUserTrackScoresById(userId);

        assertEquals(List.of(new TrackScoresDto(trackA, 5), new TrackScoresDto(trackB, -1)), result);
        verify(trackScoresRepository).findByUserId(userId);
    }

    @Test
    void getUserTrackScoresById_noScore_returnsEmptyList() {

        when(trackScoresRepository.findByUserId(userId)).thenReturn(List.of());

        List<TrackScoresDto> result = userScoreDashboardService.getUserTrackScoresById(userId);

        assertTrue(result.isEmpty());
    }

    @Test
    void getUserGenreScores_returnsTheSumsOfEveryUser() {

        List<GenreScoresDto> sums = List.of(new GenreScoresDto("JAZZ", 5), new GenreScoresDto("ROCK", 1));
        when(genreScoresRepository.sumScoresByGenre()).thenReturn(sums);

        List<GenreScoresDto> result = userScoreDashboardService.getUserGenreScores();

        assertEquals(sums, result);
        verify(genreScoresRepository).sumScoresByGenre();
    }

    @Test
    void getUserGenreScoresById_returnsEveryGenreScoreOfThisUserAsDtos() {

        when(genreScoresRepository.findByUserId(userId)).thenReturn(List.of(
                new GenreScores(userId, "JAZZ", 3),
                new GenreScores(userId, "ROCK", -2)));

        List<GenreScoresDto> result = userScoreDashboardService.getUserGenreScoresById(userId);

        assertEquals(List.of(new GenreScoresDto("JAZZ", 3), new GenreScoresDto("ROCK", -2)), result);
        verify(genreScoresRepository).findByUserId(userId);
    }

    @Test
    void getUserGenreScoresById_noScore_returnsEmptyList() {
        when(genreScoresRepository.findByUserId(userId)).thenReturn(List.of());

        List<GenreScoresDto> result = userScoreDashboardService.getUserGenreScoresById(userId);

        assertTrue(result.isEmpty());
    }

    // ---------- Artists ----------

    @Test
    void getUserArtistScores_returnsTheSumsOfEveryUser() {
        List<ArtistScoresDto> sums = List.of(new ArtistScoresDto("Glad", 12), new ArtistScoresDto("Roach", -3));
        when(artistScoresRepository.sumScoresByArtist()).thenReturn(sums);

        List<ArtistScoresDto> result = userScoreDashboardService.getUserArtistScores();

        assertEquals(sums, result);
        verify(artistScoresRepository).sumScoresByArtist();
    }

    @Test
    void getUserArtistScoresById_returnsEveryArtistScoreOfThisUserAsDtos() {

        when(artistScoresRepository.findByUserId(userId)).thenReturn(List.of(
                new ArtistScores(userId, "Glad", 8),
                new ArtistScores(userId, "Cedric-chan", -2)));

        List<ArtistScoresDto> result = userScoreDashboardService.getUserArtistScoresById(userId);

        assertEquals(List.of(new ArtistScoresDto("Glad", 8), new ArtistScoresDto("Cedric-chan", -2)), result);
        verify(artistScoresRepository).findByUserId(userId);
    }

    @Test
    void getUserArtistScoresById_noScore_returnsEmptyList() {

        when(artistScoresRepository.findByUserId(userId)).thenReturn(List.of());

        List<ArtistScoresDto> result = userScoreDashboardService.getUserArtistScoresById(userId);

        assertTrue(result.isEmpty());
    }
}