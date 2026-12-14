package com.lefredy.lestounes.service;

import com.lefredy.lestounes.schemas.TrackHeatmaps;

import java.util.List;
import java.util.UUID;

public interface TrackHeatmapsService {

    List<TrackHeatmaps> getTrackHeatmap();

    TrackHeatmaps getTrackHeatmapById(UUID id);

}
