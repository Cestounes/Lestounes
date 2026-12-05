package com.lefredy.lestounes.service;

import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import com.lefredy.lestounes.schemas.CreateTrackRequest;

import java.util.List;
import java.util.UUID;

public interface CreateTrackRequestService {

    List<CreateTrackRequest> getTrackRequests();

    CreateTrackRequest getTrackRequestsById(UUID id);

    CreateTrackRequest createTrackRequest(CreateTrackRequestDto createTrackRequestDto);
}
