package com.lefredy.lestounes.repository;

import com.lefredy.lestounes.schemas.TrackScores;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface TrackScoresRepository extends MongoRepository<TrackScores, UUID> {
}
