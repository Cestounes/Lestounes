package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.config.WebConfiguration;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.schemas.TrackHeatmaps;
import com.lefredy.lestounes.service.TrackHeatmapsService;
import com.lefredy.lestounes.service.UserService;
import com.lefredy.lestounes.utils.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
@WebMvcTest(TrackHeatmapsController.class)
@Import(WebConfiguration.class)
public class TrackHeatmapsControllerTests {

    private static final String URL = "/api/v1/metrics/heatmap";

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    TrackHeatmapsService trackHeatmapsService;

    @MockitoBean
    JwtUtil jwtUtil;
    @MockitoBean
    UserService userService;

    private TrackHeatmaps heatmap(UUID id) {
        return new TrackHeatmaps(id, 71736L, List.of(2, 1, 1, 1, 1, 1, 1), 72286L, 1.007677f);
    }

    @Test
    void getTrackHeatmaps_returns200AndEveryHeatmap() throws Exception {

        UUID id = UUID.randomUUID();
        when(trackHeatmapsService.getTrackHeatmap())
                .thenReturn(List.of(heatmap(id), heatmap(UUID.randomUUID())));

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(id.toString()))
                .andExpect(jsonPath("$[0].trackLength").value(71736));

        verify(trackHeatmapsService).getTrackHeatmap();
    }
    @Test
    void getTrackHeatmaps_noHeatmap_returns200AndEmptyList() throws Exception {

        when(trackHeatmapsService.getTrackHeatmap()).thenReturn(List.of());

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
    @Test
    void getTrackHeatmapsById_unknownId_returns404() throws Exception {

        when(trackHeatmapsService.getTrackHeatmapById(any()))
                .thenThrow(new DocumentNotFoundException("trackheatmap not found"));

        mockMvc.perform(get(URL + "/" + UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }
}
