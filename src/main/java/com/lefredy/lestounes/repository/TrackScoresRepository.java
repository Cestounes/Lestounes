package com.lefredy.lestounes.repository;

import com.lefredy.lestounes.dtos.scores.TrackScoresDto;
import com.lefredy.lestounes.schemas.TrackScores;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.UUID;

public interface TrackScoresRepository extends MongoRepository<TrackScores, UUID> {
    // Sum of the scores of all users, grouped by track
    @Aggregation(pipeline = {
            "{ $group: { _id: '$trackId', score: { $sum: '$score' } } }",
            "{ $project: { _id: 0, trackId: '$_id', score: 1 } }",
            "{ $sort: { score: -1 } }"
    })
    List<TrackScoresDto> sumScoresByTrack();
    List<TrackScores> findByUserId(UUID userId);
}
