package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.dtos.scores.ArtistScoresDto;
import com.lefredy.lestounes.dtos.scores.GenreScoresDto;
import com.lefredy.lestounes.dtos.scores.TrackScoresDto;
import com.lefredy.lestounes.service.UserScoreDashboardService;
import com.lefredy.lestounes.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v{version}/metrics/dashboard", version = "1")
public class UserScoreDashboardController {

    private final UserScoreDashboardService userScoreDashboardService;
    private final UserService userService;

    public UserScoreDashboardController(UserScoreDashboardService userScoreDashboardService, UserService userService) {
        this.userScoreDashboardService = userScoreDashboardService;
        this.userService = userService;
    }

    private UUID idOf(String username) {
        return userService.getByUsername(username).getId();
    }

    @GetMapping("/by-track")
    public ResponseEntity<List<TrackScoresDto>> getTrackScores() {
        return ResponseEntity.ok(userScoreDashboardService.getUserTrackScores());
    }

    @GetMapping("/by-track/me")
    public ResponseEntity<List<TrackScoresDto>> getMyTrackScores(@AuthenticationPrincipal String username) {
        return ResponseEntity.ok(userScoreDashboardService.getUserTrackScoresById(idOf(username)));
    }

    // GET /api/v1/metrics/dashboard/admin/by-track/{userId}   (ADMIN ONLY, see SecurityConfig)
    // Scores of user {userId}, by track
    @GetMapping("/admin/by-track/{userId}")
    public ResponseEntity<List<TrackScoresDto>> getTrackScoresOfUser(@PathVariable UUID userId) {
        return ResponseEntity.ok(userScoreDashboardService.getUserTrackScoresById(userId));
    }

    // ---------- Genres ----------

    @GetMapping("/by-genre")
    public ResponseEntity<List<GenreScoresDto>> getGenreScores() {
        return ResponseEntity.ok(userScoreDashboardService.getUserGenreScores());
    }

    @GetMapping("/by-genre/me")
    public ResponseEntity<List<GenreScoresDto>> getMyGenreScores(@AuthenticationPrincipal String username) {
        return ResponseEntity.ok(userScoreDashboardService.getUserGenreScoresById(idOf(username)));
    }

    @GetMapping("/admin/by-genre/{userId}")
    public ResponseEntity<List<GenreScoresDto>> getGenreScoresOfUser(@PathVariable UUID userId) {
        return ResponseEntity.ok(userScoreDashboardService.getUserGenreScoresById(userId));
    }

    // ---------- Artists ----------

    @GetMapping("/by-artist")
    public ResponseEntity<List<ArtistScoresDto>> getArtistScores() {
        return ResponseEntity.ok(userScoreDashboardService.getUserArtistScores());
    }

    @GetMapping("/by-artist/me")
    public ResponseEntity<List<ArtistScoresDto>> getMyArtistScores(@AuthenticationPrincipal String username) {
        return ResponseEntity.ok(userScoreDashboardService.getUserArtistScoresById(idOf(username)));
    }

    @GetMapping("/admin/by-artist/{userId}")
    public ResponseEntity<List<ArtistScoresDto>> getArtistScoresOfUser(@PathVariable UUID userId) {
        return ResponseEntity.ok(userScoreDashboardService.getUserArtistScoresById(userId));
    }
}