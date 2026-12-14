package com.lefredy.lestounes.schemas;

import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document
public class GenreScores {
    private UUID userId;
    private String genre;
    private Integer score;

    public GenreScores() {

    }

    public GenreScores(UUID userId, String genre, Integer score) {
        this.userId = userId;
        this.genre = genre;
        this.score = score;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getScore() {
        return score;
    }
}
