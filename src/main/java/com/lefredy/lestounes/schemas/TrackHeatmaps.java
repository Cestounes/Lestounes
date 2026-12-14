package com.lefredy.lestounes.schemas;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.UUID;

@Document
public class TrackHeatmaps {
    @Id
    private UUID id;
    private Long trackLength;
    private List<Integer> values;
    private Long playTime;
    private Float playRatio;

    public TrackHeatmaps(UUID id, Long trackLength, List<Integer> values, Long playTime, Float playRatio) {
        this.id = id;
        this.trackLength = trackLength;
        this.values = values;
        this.playTime = playTime;
        this.playRatio = playRatio;
    }

    public TrackHeatmaps() {

    }

    public UUID getId() {
        return id;
    }

    public Long getTrackLength() {
        return trackLength;
    }

    public List<Integer> getValues() {
        return values;
    }

    public Long getPlayTime() {
        return playTime;
    }

    public Float getPlayRatio() {
        return playRatio;
    }
}
