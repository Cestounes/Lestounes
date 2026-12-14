package com.lefredy.lestounes.service;

import com.lefredy.lestounes.dtos.scores.ArtistScoresDto;
import com.lefredy.lestounes.dtos.scores.GenreScoresDto;
import com.lefredy.lestounes.dtos.scores.TrackScoresDto;

import java.util.List;
import java.util.UUID;

public interface UserScoreDashboardService {

    List<TrackScoresDto> getUserTrackScores();

    List<TrackScoresDto> getUserTrackScoresById(UUID userId);

    List<GenreScoresDto> getUserGenreScores();

    List<GenreScoresDto> getUserGenreScoresById(UUID userId);

    List<ArtistScoresDto> getUserArtistScores();

    List<ArtistScoresDto> getUserArtistScoresById(UUID userId);

}