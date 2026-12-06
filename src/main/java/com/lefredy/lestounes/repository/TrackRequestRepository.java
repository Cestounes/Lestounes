package com.lefredy.lestounes.repository;


import com.lefredy.lestounes.schemas.TrackRequest;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface TrackRequestRepository extends MongoRepository<TrackRequest,UUID> {
}
