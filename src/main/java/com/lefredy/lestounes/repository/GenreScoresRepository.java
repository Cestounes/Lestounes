package com.lefredy.lestounes.repository;

import com.lefredy.lestounes.dtos.scores.GenreScoresDto;
import com.lefredy.lestounes.schemas.GenreScores;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.UUID;

public interface GenreScoresRepository extends MongoRepository<GenreScores, UUID> {
    // Sum of the scores of all users, grouped by genre
    @Aggregation(pipeline = {
            "{ $group: { _id: '$genre', score: { $sum: '$score' } } }",
            "{ $project: { _id: 0, genre: '$_id', score: 1 } }",
            "{ $sort: { score: -1 } }"
    })
    List<GenreScoresDto> sumScoresByGenre();
    List<GenreScores> findByUserId(UUID userId);
}
