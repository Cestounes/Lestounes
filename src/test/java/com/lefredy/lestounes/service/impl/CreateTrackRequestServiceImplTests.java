package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.constants.eRequestTrackType;
import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.CreateTrackRequestRepository;
import com.lefredy.lestounes.schemas.CreateTrackRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateTrackRequestServiceImplTests {
    @Mock
    private CreateTrackRequestRepository createTrackRequestRepository;
    @InjectMocks
    private CreateTrackRequestServiceImpl createTrackRequestService;

    private CreateTrackRequestDto dto(String url) {
        CreateTrackRequestDto dto = new CreateTrackRequestDto();
        dto.setType(eRequestTrackType.SINGLE);
        dto.setUrl(url);
        dto.setUseMusicnn(true);
        dto.setSetTitle("Come Roach");
        dto.setSetArtists(List.of("Artist A"));
        dto.setSetYear((short) 1969);
        return dto;
    }

    @Test
    void getTrackRequests_returnsEveryTrackRequest() {
        List<CreateTrackRequest> all = List.of(
                new CreateTrackRequest(dto("https://example.com/a")),
                new CreateTrackRequest(dto("https://example.com/b")));
        when(createTrackRequestRepository.findAll()).thenReturn(all);

        assertEquals(all, createTrackRequestService.getTrackRequests());
        verify(createTrackRequestRepository).findAll();
    }

    @Test
    void getTrackRequests_returnsAnEmptyListWhenThereAreNone() {
        when(createTrackRequestRepository.findAll()).thenReturn(List.of());

        assertTrue(createTrackRequestService.getTrackRequests().isEmpty());
    }

    @Test
    void getTrackRequestsById_returnsTheTrackRequest() {
        CreateTrackRequest trackRequest = new CreateTrackRequest(dto("https://example.com/a"));
        when(createTrackRequestRepository.findById(trackRequest.getId())).thenReturn(Optional.of(trackRequest));

        assertSame(trackRequest, createTrackRequestService.getTrackRequestsById(trackRequest.getId()));
        verify(createTrackRequestRepository).findById(trackRequest.getId());
    }

    @Test
    void getTrackRequestsById_throwsDocumentNotFound() {
        UUID id = UUID.randomUUID();
        when(createTrackRequestRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(DocumentNotFoundException.class, () -> createTrackRequestService.getTrackRequestsById(id));
        verify(createTrackRequestRepository).findById(id);
    }

    @Test
    void createTrackRequest_savesANewTrackRequestBuiltFromTheDto() {
        when(createTrackRequestRepository.save(any(CreateTrackRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CreateTrackRequest created = createTrackRequestService.createTrackRequest(dto("https://example.com/a"));

        ArgumentCaptor<CreateTrackRequest> captor = ArgumentCaptor.forClass(CreateTrackRequest.class);
        verify(createTrackRequestRepository).save(captor.capture());
        CreateTrackRequest saved = captor.getValue();

        assertSame(saved, created);
        assertNotNull(saved.getId());
        assertEquals(eRequestTrackType.SINGLE, saved.getType());
        assertEquals("https://example.com/a", saved.getUrl());
        assertEquals(true, saved.getUseMusicnn());
        assertEquals(Optional.of("Come Roach"), saved.getSetTitle());
        assertEquals(Optional.of(List.of("Artist A")), saved.getSetArtists());
        assertEquals(Optional.of((short) 1969), saved.getSetYear());
        assertEquals(Optional.empty(), saved.getSetAlbum());
    }

    @Test
    void createTrackRequest_returnsWhatTheRepositorySaved() {
        CreateTrackRequest persisted = new CreateTrackRequest(dto("https://example.com/persisted"));
        when(createTrackRequestRepository.save(any(CreateTrackRequest.class))).thenReturn(persisted);

        assertSame(persisted, createTrackRequestService.createTrackRequest(dto("https://example.com/a")));
    }

    @Test
    void createTrackRequest_givesEachRequestItsOwnId() {
        when(createTrackRequestRepository.save(any(CreateTrackRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CreateTrackRequest first = createTrackRequestService.createTrackRequest(dto("https://example.com/a"));
        CreateTrackRequest second = createTrackRequestService.createTrackRequest(dto("https://example.com/a"));

        assertNotEquals(first.getId(), second.getId());
    }
}
