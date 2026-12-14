package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.dtos.TopStatsFilterDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.schemas.TopStats;
import com.lefredy.lestounes.service.TopStatsService;
import jakarta.validation.Valid;
import org.springframework.data.mongodb.core.aggregation.SelectionOperators;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v{version}/metrics/dashboard/top-stats",version = "1")
public class TopStatsController {

    private final TopStatsService topStatsService;

    public TopStatsController(TopStatsService topStatsService) {
        this.topStatsService = topStatsService;
    }

    @GetMapping("")
    ResponseEntity<List<TopStats>> getAllStats(@Valid @ModelAttribute TopStatsFilterDto topStatsFilterDto ){
       return ResponseEntity.ok( topStatsService.getTopStats(topStatsFilterDto));
    }
    @GetMapping("/{id}")
    ResponseEntity<TopStats> getStatsById(@PathVariable UUID id) throws DocumentNotFoundException{
        return ResponseEntity.ok( topStatsService.getTopStatsById(id));
    }
}
