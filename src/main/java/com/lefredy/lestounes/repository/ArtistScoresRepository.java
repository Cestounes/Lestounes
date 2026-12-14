package com.lefredy.lestounes.repository;

import com.lefredy.lestounes.schemas.ArtistScores;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface ArtistScoresRepository extends MongoRepository<ArtistScores, UUID> {
}
