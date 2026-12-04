package com.lefredy.lestounes.repository;


import com.lefredy.lestounes.schemas.CreateTrackRequest;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface CreateTrackRequestRepository extends MongoRepository<CreateTrackRequest,UUID> {
}
