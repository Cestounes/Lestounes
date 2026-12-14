package com.lefredy.lestounes.service.impl;


import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.TrackHeatmapsRepository;
import com.lefredy.lestounes.schemas.TrackHeatmaps;
import com.lefredy.lestounes.service.TrackHeatmapsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TrackHeatmapsServiceImpl implements TrackHeatmapsService {

    private final TrackHeatmapsRepository trackHeatmapsRepository;

    public TrackHeatmapsServiceImpl(TrackHeatmapsRepository trackHeatmapsRepository) {
        this.trackHeatmapsRepository = trackHeatmapsRepository;
    }

    @Override
    public List<TrackHeatmaps> getTrackHeatmap() {
        return trackHeatmapsRepository.findAll();
    }

    @Override
    public TrackHeatmaps getTrackHeatmapById(UUID id) throws DocumentNotFoundException {
        return trackHeatmapsRepository.findById(id).orElseThrow(() -> new DocumentNotFoundException("track no found"));
    }
}
