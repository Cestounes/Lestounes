package com.lefredy.lestounes.service;

import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import com.lefredy.lestounes.schemas.TrackRequest;

import java.util.List;
import java.util.UUID;

public interface TrackRequestService {

    List<TrackRequest> getTrackRequests();

    TrackRequest getTrackRequestsById(UUID id);

    TrackRequest createTrackRequest(CreateTrackRequestDto createTrackRequestDto);
}
