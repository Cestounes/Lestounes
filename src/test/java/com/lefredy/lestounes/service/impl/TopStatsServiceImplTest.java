package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.TopStatsFilterDto;
import com.lefredy.lestounes.repository.TopStatsRepository;
import com.lefredy.lestounes.schemas.TopStats;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class TopStatsServiceImplTest {
    @Mock
    private MongoTemplate mongoTemplate;
    @Mock
    private TopStatsRepository topStatsRepository;
    @InjectMocks
    private TopStatsServiceImpl topStatsService;

    @Test
    void getTopStats_AtDate() {
        TopStatsFilterDto topStatsFilterDto = new TopStatsFilterDto();
        topStatsFilterDto.setBeforeDate(new Date(10));
        topStatsFilterDto.setAtDate(new Date(999));
        topStatsFilterDto.setAfterDate(new Date(1000));
        topStatsFilterDto.setPage(1);
        topStatsFilterDto.setPageNbLimit(1000);
        when(mongoTemplate.find(any(Query.class), eq(TopStats.class))).thenReturn(List.of(new TopStats()));
        List<TopStats> result = topStatsService.getTopStats(topStatsFilterDto);
        assertEquals(1, result.size());
        verify(mongoTemplate).find(any(Query.class), eq(TopStats.class));
    }

    @Test
    void getTopStatsById() {
        TopStats topStatsTest = new TopStats();
        when(topStatsRepository.findById(any())).thenReturn(Optional.of(topStatsTest));
        topStatsService.getTopStatsById(UUID.randomUUID());
        verify(topStatsRepository).findById(any());
    }
}