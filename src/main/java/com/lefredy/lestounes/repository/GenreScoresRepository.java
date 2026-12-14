package com.lefredy.lestounes.repository;

import com.lefredy.lestounes.schemas.GenreScores;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface GenreScoresRepository extends MongoRepository<GenreScores, UUID> {
}
