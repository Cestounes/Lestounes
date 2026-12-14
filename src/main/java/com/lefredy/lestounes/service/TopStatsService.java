package com.lefredy.lestounes.service;

import com.lefredy.lestounes.dtos.TopStatsFilterDto;
import com.lefredy.lestounes.schemas.TopStats;

import java.util.List;
import java.util.UUID;

public interface TopStatsService {
     List<TopStats> getTopStats(TopStatsFilterDto filterDto);
     TopStats getTopStatsById(UUID uuid);
}
