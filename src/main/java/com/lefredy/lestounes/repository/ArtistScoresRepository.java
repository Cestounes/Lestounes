package com.lefredy.lestounes.repository;

import com.lefredy.lestounes.dtos.scores.ArtistScoresDto;
import com.lefredy.lestounes.schemas.ArtistScores;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.UUID;

public interface ArtistScoresRepository extends MongoRepository<ArtistScores, UUID> {
    // Sum of the scores of all users, grouped by artist
    @Aggregation(pipeline = {
            "{ $group: { _id: '$artist', score: { $sum: '$score' } } }",
            "{ $project: { _id: 0, artist: '$_id', score: 1 } }",
            "{ $sort: { score: -1 } }"
    })
    List<ArtistScoresDto> sumScoresByArtist();
    List<ArtistScores> findByUserId(UUID id);
}
