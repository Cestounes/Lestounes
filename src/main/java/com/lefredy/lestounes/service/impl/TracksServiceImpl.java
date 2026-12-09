package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.user.TracksFilterDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.TracksRepository;
import com.lefredy.lestounes.schemas.Tracks;
import com.lefredy.lestounes.service.TracksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
public class TracksServiceImpl implements TracksService {

    private final TracksRepository tracksRepository;

    private final MongoTemplate mongoTemplate;

    @Value("${MUSIC_ROOT:./music}")
    private String musicRoot;

    public TracksServiceImpl(TracksRepository tracksRepository, MongoTemplate mongoTemplate) {
        this.tracksRepository = tracksRepository;
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public List<Tracks> getTracksFiltered(TracksFilterDto tracksFilterDto) {
        Query query = new Query();

        addContainsFilter(query, "title", tracksFilterDto.getTitle());
        addContainsFilter(query, "artists", tracksFilterDto.getArtists());
        addContainsFilter(query, "album", tracksFilterDto.getAlbum());
        addContainsFilter(query, "albumArtist", tracksFilterDto.getAlbumArtist());

        if (tracksFilterDto.getGenre() != null && !tracksFilterDto.getGenre().isBlank()) {
            query.addCriteria(Criteria.where("genres").is(tracksFilterDto.getGenre().toLowerCase(Locale.ROOT)));
        }
        if (tracksFilterDto.getUpdatedSince() != null) {
            query.addCriteria(Criteria.where("updatedAt").gte(tracksFilterDto.getUpdatedSince()));
        }

        query.with(PageRequest.of(tracksFilterDto.getPage(), tracksFilterDto.getPageNbLimit(), Sort.by("title")));

        return mongoTemplate.find(query, Tracks.class);
    }

    private void addContainsFilter(Query query, String field, String value){
        if (value != null && !value.isBlank()) {
            query.addCriteria(Criteria.where(field).regex(Pattern.quote(value),"i"));
        }
    }
    @Override
    public Tracks getTrackById(UUID id) throws DocumentNotFoundException {
        return tracksRepository.findById(id).orElseThrow(() -> new DocumentNotFoundException("track no found"));
    }
    @Override
    public Resource getTrackFileById(UUID id) {
        Tracks track = getTrackById(id);

        Path filePath = Paths.get(musicRoot).resolve(track.getPath()).normalize();
        Resource resource = new FileSystemResource(filePath);

        if(!resource.exists()) {
            throw new DocumentNotFoundException();
        }

        return resource;
    }
}
