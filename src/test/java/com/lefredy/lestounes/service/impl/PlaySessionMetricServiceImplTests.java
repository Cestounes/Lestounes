package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.constants.eMediaStartAction;
import com.lefredy.lestounes.constants.eMediaStopAction;
import com.lefredy.lestounes.dtos.playsession.PlaySessionMetricDto;
import com.lefredy.lestounes.repository.MongoPlaySessionMetricsRepository;
import com.lefredy.lestounes.schemas.PlaySessionMetrics;
import com.lefredy.lestounes.schemas.User;
import com.lefredy.lestounes.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PlaySessionMetricServiceImplTests {
    @Mock
    private MongoPlaySessionMetricsRepository playSessionMetricsRepository;
    @Mock
    private UserService userService;
    @InjectMocks
    private PlaySessionMetricServiceImpl playSessionMetricService;

    private PlaySessionMetricDto createDto() {
        return new PlaySessionMetricDto(UUID.randomUUID(), "/running/boon", 0L, 1000L,
                eMediaStartAction.START, eMediaStopAction.END, new Date());
    }

    @Test
    void getUsersMetrics_returnAllMetrics() {
        List<PlaySessionMetrics> metrics = List.of(new PlaySessionMetrics(createDto(), UUID.randomUUID()), new PlaySessionMetrics(createDto(),UUID.randomUUID()));
        when(playSessionMetricsRepository.findAll()).thenReturn(metrics);
        assertEquals(metrics, playSessionMetricService.getUsersMetrics());
        verify(playSessionMetricsRepository).findAll();
    }

    @Test
    void getThisUserMetric_returnUserMetrics() {
        UUID userId = UUID.randomUUID();
        List<PlaySessionMetrics> metrics = List.of(new PlaySessionMetrics(createDto(),UUID.randomUUID()));
        when(playSessionMetricsRepository.findByUserId(userId)).thenReturn(metrics);
        assertEquals(metrics, playSessionMetricService.getThisUserMetric(userId));
        verify(playSessionMetricsRepository).findByUserId(userId);
    }

    @Test
    void createPlaySessionMetric_returnSavedMetric() {
        PlaySessionMetricDto dto = createDto();
        User testUser = new User();
        testUser.setId(UUID.randomUUID());
        when(playSessionMetricsRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(userService.getByUsername(any())).thenReturn(testUser);
        PlaySessionMetrics saved = playSessionMetricService.createPlaySessionMetric("cacabag",dto);

        assertEquals(dto.trackId(), saved.getTrackId());
        assertEquals("/running/boon", saved.getTrackPath());
        verify(playSessionMetricsRepository).save(any());
    }
}