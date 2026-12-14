package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.config.WebConfiguration;
import com.lefredy.lestounes.dtos.TopStatsFilterDto;
import com.lefredy.lestounes.dtos.user.TracksFilterDto;
import com.lefredy.lestounes.schemas.TopStats;
import com.lefredy.lestounes.schemas.Tracks;
import com.lefredy.lestounes.service.TopStatsService;
import com.lefredy.lestounes.service.UserService;
import com.lefredy.lestounes.utils.JwtUtil;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.text.DateFormat;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TopStatsController.class)
@Import(WebConfiguration.class)
class TopStatsControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    TopStatsService topStatsService;
    //REGION : AUTHENTIFICATION
    @MockitoBean
    UserService userService;
    @MockitoBean
    JwtUtil jwtUtil;
    //REGION : AUTHENTIFICATION
    @Test
    void getAllStats_return200andTheTopStats() throws Exception {
        TopStats topStats = new TopStats();
        when(topStatsService.getTopStats(any())).thenReturn(List.of(topStats));
        mockMvc.perform(get("/api/v1/metrics/dashboard/top-stats"))
                .andExpect(jsonPath("$.length()").value(1));

        verify(topStatsService).getTopStats(any());
    }
    @Test
    void getAllStats_return200andFilteredTopStats() throws Exception {

        TopStats topStats = new TopStats();
        Date beforeDate = (new Date(1000));
        Date afterDate = (new Date(10));
        Date atDate = (new Date(999));
        String beforeDateIso = beforeDate.toInstant()
                .atZone(java.time.ZoneOffset.UTC)
                .toLocalDate()
                .format(DateTimeFormatter.ISO_DATE);
        String afterDateIso = afterDate.toInstant()
                .atZone(java.time.ZoneOffset.UTC)
                .toLocalDate()
                .format(DateTimeFormatter.ISO_DATE);
        String atDateIso = atDate.toInstant()
                .atZone(java.time.ZoneOffset.UTC)
                .toLocalDate()
                .format(DateTimeFormatter.ISO_DATE);;
        when(topStatsService.getTopStats(any())).thenReturn(List.of(topStats));
        mockMvc.perform(get("/api/v1/metrics/dashboard/top-stats")
                        .param("beforeDate", beforeDateIso)
                        .param("afterDate", afterDateIso)
                        .param("atDate",atDateIso))
                .andExpect(jsonPath("$.length()").value(1));
        ArgumentCaptor<TopStatsFilterDto> captor = ArgumentCaptor.forClass(TopStatsFilterDto.class);
        verify(topStatsService).getTopStats(captor.capture());
        assertEquals(afterDateIso, captor.getValue().getAfterDate().toInstant()
                .atZone(java.time.ZoneOffset.UTC)
                .toLocalDate()
                .format(DateTimeFormatter.ISO_DATE));
        assertEquals(beforeDateIso, captor.getValue().getBeforeDate().toInstant()
                .atZone(java.time.ZoneOffset.UTC)
                .toLocalDate()
                .format(DateTimeFormatter.ISO_DATE));
        assertEquals(atDateIso,captor.getValue().getAtDate().toInstant()
                .atZone(java.time.ZoneOffset.UTC)
                .toLocalDate()
                .format(DateTimeFormatter.ISO_DATE));

    }

    @Test
    void getStatsById() throws Exception {
        when(topStatsService.getTopStatsById(any())).thenReturn(new TopStats());
        mockMvc.perform(get("/api/v1/metrics/dashboard/top-stats/" + UUID.randomUUID()))
                .andExpect(status().isOk());
        verify(topStatsService).getTopStatsById(any());

    }


//    @Test
//    void getTracksFilter_returns200AndTheTracks() throws Exception {
//        Tracks track = new Tracks();
//        track.setTitle("Roach");
//        when(tracksService.getTracksFiltered(any())).thenReturn(List.of(track));
//
//        mockMvc.perform(get("/api/v1/library/track")
//                        .param("genre", "jazz")
//                        .param("title", "Roach")
//                        .param("album", "Single")
//                        .param("artists", "Glad")
//                        .param("albumArtist", "Glad")
//                        .param("page", "0")
//                        .param("pageNbLimit", "10"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.length()").value(1))
//                .andExpect(jsonPath("$[0].title").value("Roach"));
//
//        verify(tracksService).getTracksFiltered(any());
//    }
}