package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.service.CreateTrackRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v{version}/library/trackrequest",version = "1")
public class CreateTrackRequestController {

    @Autowired
    CreateTrackRequestService createTrackRequestService;
}
