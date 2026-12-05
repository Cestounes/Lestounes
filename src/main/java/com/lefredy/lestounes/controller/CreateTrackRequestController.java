package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.schemas.CreateTrackRequest;
import com.lefredy.lestounes.service.CreateTrackRequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v{version}/library/trackrequest",version = "1")
public class CreateTrackRequestController {

    @Autowired
    private CreateTrackRequestService createTrackRequestService;

    @GetMapping("")
    public ResponseEntity<List<CreateTrackRequest>> getCreateTrackRequest() {
        return ResponseEntity.ok(createTrackRequestService.getTrackRequests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateTrackRequest> getCreateTrackRequestById(@PathVariable UUID id) throws DocumentNotFoundException {
        return ResponseEntity.ok(createTrackRequestService.getTrackRequestsById(id));
    }

    @PostMapping("")
    public ResponseEntity<CreateTrackRequest> postCreateTrackRequest(@Valid @RequestBody CreateTrackRequestDto createTrackRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createTrackRequestService.createTrackRequest(createTrackRequestDto));
    }
}
