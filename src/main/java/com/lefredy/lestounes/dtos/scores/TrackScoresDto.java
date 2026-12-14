package com.lefredy.lestounes.dtos.scores;

import java.util.UUID;

public record TrackScoresDto(UUID trackId, int score) {
}
