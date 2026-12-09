package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.TrackRequestRepository;
import com.lefredy.lestounes.schemas.TrackRequest;
import com.lefredy.lestounes.service.TrackRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TrackRequestServiceImpl implements TrackRequestService {

    private final TrackRequestRepository trackRequestRepository;

    public TrackRequestServiceImpl(TrackRequestRepository trackRequestRepository) {
        this.trackRequestRepository = trackRequestRepository;
    }

    @Override
    public List<TrackRequest> getTrackRequests() {
        return trackRequestRepository.findAll();
    }

    @Override
    public TrackRequest getTrackRequestsById(UUID id) {
        return trackRequestRepository.findById(id).orElseThrow(DocumentNotFoundException::new);
    }

    @Override
    public TrackRequest createTrackRequest(CreateTrackRequestDto createTrackRequestDto) {
        TrackRequest createTrackRequest = new TrackRequest(createTrackRequestDto);
        return trackRequestRepository.save(createTrackRequest);
    }
}
