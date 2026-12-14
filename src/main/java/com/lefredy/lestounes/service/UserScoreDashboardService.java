package com.lefredy.lestounes.service;

import com.lefredy.lestounes.schemas.ArtistScores;
import com.lefredy.lestounes.schemas.GenreScores;
import com.lefredy.lestounes.schemas.TrackScores;

import java.util.List;
import java.util.UUID;

public interface UserScoreDashboardService {

    List<TrackScores> getUserTrackScores();

    TrackScores getUserTrackScoresById(UUID id);

    TrackScores getUserTrackScoresByUser(String username);

    List<GenreScores> getUserGenreScores();

    GenreScores getUserGenreScoresById(UUID id);

    GenreScores getUserGenreScoreByUsername(String username);

    List<ArtistScores> getUserArtistScores();

    ArtistScores getUserArtistScoresById(UUID id);

    ArtistScores getUserArtistScoresByUsername(String username);
}
