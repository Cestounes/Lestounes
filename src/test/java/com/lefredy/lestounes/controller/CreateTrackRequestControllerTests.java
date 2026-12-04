package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.config.WebConfiguration;
import com.lefredy.lestounes.repository.CreateTrackRequestRepository;
import com.lefredy.lestounes.repository.MongoUserRepository;
import com.lefredy.lestounes.service.CreateTrackRequestService;
import com.lefredy.lestounes.service.PlaylistsService;
import com.lefredy.lestounes.service.UserService;
import com.lefredy.lestounes.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CreateTrackRequestController.class)
@Import(WebConfiguration.class)
public class CreateTrackRequestControllerTests {
    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    CreateTrackRequestService createTrackRequestService;

    @MockitoBean
    MongoUserRepository mongoUserRepository;

    @MockitoBean
    JwtUtil jwtUtil;
}
