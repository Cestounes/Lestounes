package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.config.WebConfiguration;
import com.lefredy.lestounes.constants.eRequestTrackType;
import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.schemas.CreateTrackRequest;
import com.lefredy.lestounes.service.CreateTrackRequestService;
import com.lefredy.lestounes.service.UserService;
import com.lefredy.lestounes.utils.JwtUtil;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CreateTrackRequestController.class)
@Import(WebConfiguration.class)
public class CreateTrackRequestControllerTests {

    private static final String URL = "/api/v1/library/trackrequest";

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    CreateTrackRequestService createTrackRequestService;

    @MockitoBean
    UserService userService;

    @MockitoBean
    JwtUtil jwtUtil;

    private CreateTrackRequest trackRequest(String url) {
        CreateTrackRequestDto dto = new CreateTrackRequestDto();
        dto.setType(eRequestTrackType.SINGLE);
        dto.setUrl(url);
        dto.setUseMusicnn(true);
        dto.setSetTitle("Come Together");
        return new CreateTrackRequest(dto);
    }

    @Test
    void getTrackRequests_returns200AndAllTrackRequests() throws Exception {
        when(createTrackRequestService.getTrackRequests())
                .thenReturn(List.of(trackRequest("https://example.com/a"), trackRequest("https://example.com/b")));

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].url").value("https://example.com/a"))
                .andExpect(jsonPath("$[1].url").value("https://example.com/b"));

        verify(createTrackRequestService).getTrackRequests();
    }

    @Test
    void getTrackRequests_returns200AndAnEmptyList() throws Exception {
        when(createTrackRequestService.getTrackRequests()).thenReturn(List.of());

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void getTrackRequestById_returns200AndOneTrackRequest() throws Exception {
        CreateTrackRequest trackRequest = trackRequest("https://example.com/a");
        when(createTrackRequestService.getTrackRequestsById(trackRequest.getId())).thenReturn(trackRequest);

        mockMvc.perform(get(URL + "/" + trackRequest.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(trackRequest.getId().toString()))
                .andExpect(jsonPath("$.url").value("https://example.com/a"))
                .andExpect(jsonPath("$.useMusicnn").value(true))
                .andExpect(jsonPath("$.setTitle").value("Come Together"));

        verify(createTrackRequestService).getTrackRequestsById(trackRequest.getId());
    }

    @Test
    void getTrackRequestById_unknownId_returns404() throws Exception {
        when(createTrackRequestService.getTrackRequestsById(any(UUID.class)))
                .thenThrow(new DocumentNotFoundException());

        mockMvc.perform(get(URL + "/" + UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    @Test
    void getTrackRequestById_invalidUuid_returns400() throws Exception {
        mockMvc.perform(get(URL + "/not-a-uuid"))
                .andExpect(status().isBadRequest());

        verify(createTrackRequestService, never()).getTrackRequestsById(any());
    }

    @Test
    void postTrackRequest_returns201AndTheCreatedTrackRequest() throws Exception {
        CreateTrackRequest created = trackRequest("https://example.com/a");
        when(createTrackRequestService.createTrackRequest(any(CreateTrackRequestDto.class))).thenReturn(created);

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "type": "SINGLE",
                                    "url": "https://example.com/a",
                                    "useMusicnn": true,
                                    "setTitle": "Come Together"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(created.getId().toString()))
                .andExpect(jsonPath("$.url").value("https://example.com/a"));
    }

    @Test
    void postTrackRequest_passesTheRequestBodyToTheService() throws Exception {
        when(createTrackRequestService.createTrackRequest(any(CreateTrackRequestDto.class)))
                .thenReturn(trackRequest("https://example.com/a"));

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "type": "PLAYLIST",
                                    "url": "https://example.com/a",
                                    "useMusicnn": false,
                                    "setTitle": "Come Together",
                                    "setArtists": ["Artist A", "Artist B"],
                                    "setTrackNumber": 7,
                                    "setYear": 1969
                                }
                                """))
                .andExpect(status().isCreated());

        ArgumentCaptor<CreateTrackRequestDto> captor = ArgumentCaptor.forClass(CreateTrackRequestDto.class);
        verify(createTrackRequestService).createTrackRequest(captor.capture());
        CreateTrackRequestDto sent = captor.getValue();

        assertEquals(eRequestTrackType.PLAYLIST, sent.getType());
        assertEquals("https://example.com/a", sent.getUrl());
        assertEquals(false, sent.getUseMusicnn());
        assertEquals(Optional.of("Come Together"), sent.getSetTitle());
        assertEquals(Optional.of(List.of("Artist A", "Artist B")), sent.getSetArtists());
        assertEquals(Optional.of(7), sent.getSetTrackNumber());
        assertEquals(Optional.of((short) 1969), sent.getSetYear());
        // fields left out of the body stay empty
        assertEquals(Optional.empty(), sent.getSetAlbum());
        assertEquals(Optional.empty(), sent.getSetGenres());
    }

    @Test
    void postTrackRequest_returns400WhenTheUrlIsTooLong() throws Exception {
        String tooLong = "https://example.com/" + "a".repeat(200);

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "type": "SINGLE",
                                    "url": "%s"
                                }
                                """.formatted(tooLong)))
                .andExpect(status().isBadRequest());

        verify(createTrackRequestService, never()).createTrackRequest(any());
    }

    @Test
    void postTrackRequest_returns400WhenTheTypeIsUnknown() throws Exception {
        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "type": "NOT_A_TYPE",
                                    "url": "https://example.com/a"
                                }
                                """))
                .andExpect(status().isBadRequest());

        verify(createTrackRequestService, never()).createTrackRequest(any());
    }

    @Test
    void postTrackRequest_returns400WhenTheTypeIsMissing() throws Exception {
        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "url": "https://example.com/a"
                            }
                            """))
                .andExpect(status().isBadRequest());

        verify(createTrackRequestService, never()).createTrackRequest(any());
    }
}