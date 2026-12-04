package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.CreateTrackRequestRepository;
import com.lefredy.lestounes.schemas.CreateTrackRequest;
import com.lefredy.lestounes.service.CreateTrackRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CreateTrackRequestServiceImpl implements CreateTrackRequestService {

    @Autowired
    private CreateTrackRequestService createTrackRequestService;
    @Autowired
    private CreateTrackRequestRepository trackRequestRepository;

    @Override
    public List<CreateTrackRequest> getTrackRequests() throws DocumentNotFoundException {
        return trackRequestRepository.findAll();
    }

    @Override
    public CreateTrackRequest getTrackRequestsById(UUID id) {
        return trackRequestRepository.findById(id).orElseThrow(DocumentNotFoundException::new);
    }

    @Override
    public CreateTrackRequest createTrackRequest(CreateTrackRequestDto createTrackRequestDto) {
        CreateTrackRequest createTrackRequest = new CreateTrackRequest(createTrackRequestDto);
        return trackRequestRepository.save(createTrackRequest);
    }
}
