package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.TopStatsFilterDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.TopStatsRepository;
import com.lefredy.lestounes.schemas.TopStats;
import com.lefredy.lestounes.service.TopStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import java.util.List;
import java.util.UUID;
@Service
public class TopStatsServiceImpl implements TopStatsService {
    private final MongoTemplate mongoTemplate;
    private final TopStatsRepository topStatsRepository;
    public TopStatsServiceImpl(MongoTemplate mongoTemplate, TopStatsRepository topStatsRepository) {
        this.mongoTemplate = mongoTemplate;
        this.topStatsRepository = topStatsRepository;
    }

    @Override
    public List<TopStats> getTopStats(TopStatsFilterDto filterDto) {
        Query query = new Query();
        if (filterDto.getAtDate() != null || filterDto.getBeforeDate() != null || filterDto.getAfterDate() != null){
            query.addCriteria(timestampCriteria(filterDto));
        }
        query.with(PageRequest.of(filterDto.getPage(),filterDto.getPageNbLimit()));
        return mongoTemplate.find(query,TopStats.class);
    }
    public Criteria timestampCriteria(TopStatsFilterDto filterDto){
        Criteria criteria = Criteria.where("timestamp");

        if (filterDto.getAtDate() != null){
            return criteria.eq(filterDto.getAtDate());
        }
        if (filterDto.getBeforeDate() != null){
            criteria.lt(filterDto.getBeforeDate());
        }
        if (filterDto.getAfterDate() != null){
            criteria.gt(filterDto.getAtDate());
        }
        return criteria;
    }

    @Override
    public TopStats getTopStatsById(UUID uuid) {
        return topStatsRepository.findById(uuid).orElseThrow(() -> new DocumentNotFoundException("TopStat not found"));
    }
}
