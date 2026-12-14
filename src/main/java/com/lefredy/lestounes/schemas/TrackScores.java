package com.lefredy.lestounes.schemas;

import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document
public class TrackScores {

    private UUID userId;
    private UUID trackId;
    private Integer score;

    public TrackScores(UUID userId, UUID trackId, Integer score) {
        this.userId = userId;
        this.trackId = trackId;
        this.score = score;
    }

    public TrackScores() {

    }

    public UUID getTrackId() {
        return trackId;
    }

    public Integer getScore() {
        return score;
    }

    public UUID getUserId() {
        return userId;
    }
}
