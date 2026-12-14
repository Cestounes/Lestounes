package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.schemas.ArtistScores;
import com.lefredy.lestounes.schemas.GenreScores;
import com.lefredy.lestounes.schemas.TrackScores;
import com.lefredy.lestounes.service.UserScoreDashboardService;

import java.util.List;
import java.util.UUID;

public class UserScoreDashboardServiceImpl implements UserScoreDashboardService {
    @Override
    public List<TrackScores> getUserTrackScores() {
        return List.of();
    }

    @Override
    public TrackScores getUserTrackScoresById(UUID id) {
        return null;
    }

    @Override
    public TrackScores getUserTrackScoresByUser(String username) {
        return null;
    }

    @Override
    public List<GenreScores> getUserGenreScores() {
        return List.of();
    }

    @Override
    public GenreScores getUserGenreScoresById(UUID id) {
        return null;
    }

    @Override
    public GenreScores getUserGenreScoreByUsername(String username) {
        return null;
    }

    @Override
    public List<ArtistScores> getUserArtistScores() {
        return List.of();
    }

    @Override
    public ArtistScores getUserArtistScoresById(UUID id) {
        return null;
    }

    @Override
    public ArtistScores getUserArtistScoresByUsername(String username) {
        return null;
    }
}
