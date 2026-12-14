package com.lefredy.lestounes.repository;


import com.lefredy.lestounes.schemas.TrackHeatmaps;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface TrackHeatmapsRepository extends MongoRepository<TrackHeatmaps,UUID> {
}
