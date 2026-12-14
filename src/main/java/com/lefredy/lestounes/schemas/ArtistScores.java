package com.lefredy.lestounes.schemas;

import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document
public class ArtistScores {

    private UUID userId;
    private String artist;
    private Integer score;

    public ArtistScores() {

    }

    public ArtistScores(UUID userId, String artist, Integer score) {
        this.userId = userId;
        this.artist = artist;
        this.score = score;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getArtist() {
        return artist;
    }

    public Integer getScore() {
        return score;
    }
}
