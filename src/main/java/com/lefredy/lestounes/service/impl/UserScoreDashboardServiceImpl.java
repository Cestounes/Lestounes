package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.scores.ArtistScoresDto;
import com.lefredy.lestounes.dtos.scores.GenreScoresDto;
import com.lefredy.lestounes.dtos.scores.TrackScoresDto;
import com.lefredy.lestounes.repository.ArtistScoresRepository;
import com.lefredy.lestounes.repository.GenreScoresRepository;
import com.lefredy.lestounes.repository.TrackScoresRepository;
import com.lefredy.lestounes.service.UserScoreDashboardService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserScoreDashboardServiceImpl implements UserScoreDashboardService {

    private final TrackScoresRepository trackScoresRepository;

    private final GenreScoresRepository genreScoresRepository;

    private final ArtistScoresRepository artistScoresRepository;

    public UserScoreDashboardServiceImpl(TrackScoresRepository trackScoresRepository, GenreScoresRepository genreScoresRepository, ArtistScoresRepository artistScoresRepository) {
        this.trackScoresRepository = trackScoresRepository;
        this.genreScoresRepository = genreScoresRepository;
        this.artistScoresRepository = artistScoresRepository;
    }

    @Override
    public List<TrackScoresDto> getUserTrackScores() {
        return trackScoresRepository.sumScoresByTrack();
    }

    @Override
    public List<TrackScoresDto> getUserTrackScoresById(UUID userId) {
        return trackScoresRepository.findByUserId(userId)
                .stream()
                .map(score -> new TrackScoresDto(score.getTrackId(), score.getScore()))
                .toList();
    }

    @Override
    public List<GenreScoresDto> getUserGenreScores() {
        return genreScoresRepository.sumScoresByGenre();
    }

    @Override
    public List<GenreScoresDto> getUserGenreScoresById(UUID userId) {
        return genreScoresRepository.findByUserId(userId)
                .stream()
                .map(score -> new GenreScoresDto(score.getGenre(), score.getScore()))
                .toList();
    }

    @Override
    public List<ArtistScoresDto> getUserArtistScores() {
        return artistScoresRepository.sumScoresByArtist();
    }

    @Override
    public List<ArtistScoresDto> getUserArtistScoresById(UUID userId) {
        return artistScoresRepository.findByUserId(userId)
                .stream()
                .map(score -> new ArtistScoresDto(score.getArtist(), score.getScore()))
                .toList();
    }
}
