package com.lefredy.lestounes.controller;


import com.lefredy.lestounes.schemas.TrackHeatmaps;
import com.lefredy.lestounes.service.TrackHeatmapsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v{version}/metrics/heatmap", version = "1")
public class TrackHeatmapsController {

    private final TrackHeatmapsService trackHeatmapsService;

    public TrackHeatmapsController(TrackHeatmapsService trackHeatmapsService) {
        this.trackHeatmapsService = trackHeatmapsService;
    }

    @GetMapping("")
    public ResponseEntity<List<TrackHeatmaps>> getTrackHeatmaps() {
        return ResponseEntity.ok(trackHeatmapsService.getTrackHeatmap());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrackHeatmaps> getTrackHeatmapsById(@PathVariable UUID id) {
        return ResponseEntity.ok(trackHeatmapsService.getTrackHeatmapById(id));
    }
}
