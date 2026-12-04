package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.repository.CreateTrackRequestRepository;
import com.lefredy.lestounes.service.CreateTrackRequestService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class CreateTrackRequestServiceImplTests {
    @Mock
    private CreateTrackRequestRepository createTrackRequestRepository;
    @InjectMocks
    private CreateTrackRequestService createTrackRequestService;

}
