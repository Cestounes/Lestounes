package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.repository.TrackHeatmapsRepository;
import com.lefredy.lestounes.schemas.TrackHeatmaps;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TrackHeatmapsServiceImplTests {

    @Mock
    private TrackHeatmapsRepository trackHeatmapsRepository;

    @InjectMocks
    private TrackHeatmapsServiceImpl trackHeatmapsService;

    private TrackHeatmaps heatmap(UUID id) {
        return new TrackHeatmaps(id, 71736L, List.of(2, 1, 1, 1, 1, 1, 1), 72286L, 1.007677f);
    }
    @Test
    void getTrackHeatmap_returnsEveryHeatmap() {

        List<TrackHeatmaps> heatmaps = List.of(heatmap(UUID.randomUUID()), heatmap(UUID.randomUUID()));
        when(trackHeatmapsRepository.findAll()).thenReturn(heatmaps);

        List<TrackHeatmaps> result = trackHeatmapsService.getTrackHeatmap();

        assertEquals(heatmaps, result);
        verify(trackHeatmapsRepository).findAll();
    }
    @Test
    void getTrackHeatmap_noHeatmap_returnsEmptyList() {

        when(trackHeatmapsRepository.findAll()).thenReturn(List.of());

        List<TrackHeatmaps> result = trackHeatmapsService.getTrackHeatmap();

        assertTrue(result.isEmpty());
    }
}
