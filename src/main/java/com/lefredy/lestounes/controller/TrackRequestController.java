package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.schemas.TrackRequest;
import com.lefredy.lestounes.service.TrackRequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v{version}/library/trackrequest",version = "1")
public class TrackRequestController {

    private final TrackRequestService createTrackRequestService;

    public TrackRequestController(TrackRequestService createTrackRequestService) {
        this.createTrackRequestService = createTrackRequestService;
    }

    @GetMapping("")
    public ResponseEntity<List<TrackRequest>> getCreateTrackRequest() {
        return ResponseEntity.ok(createTrackRequestService.getTrackRequests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrackRequest> getCreateTrackRequestById(@PathVariable UUID id) throws DocumentNotFoundException {
        return ResponseEntity.ok(createTrackRequestService.getTrackRequestsById(id));
    }

    @PostMapping("")
    public ResponseEntity<TrackRequest> postCreateTrackRequest(@Valid @RequestBody CreateTrackRequestDto createTrackRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createTrackRequestService.createTrackRequest(createTrackRequestDto));
    }
}
