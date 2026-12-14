package com.lefredy.lestounes.repository;

import com.lefredy.lestounes.schemas.TopStats;
import com.lefredy.lestounes.schemas.Tracks;
import com.lefredy.lestounes.schemas.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface TopStatsRepository extends MongoRepository<TopStats, UUID> {
}
