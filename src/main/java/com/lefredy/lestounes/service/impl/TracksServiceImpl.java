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
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

@Service
public class TracksServiceImpl implements TracksService {

    @Autowired
    private TracksRepository tracksRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Value("${MUSIC_ROOT:./music}")
    private String musicRoot;
    private static final List<String> FAKE_ARTISTS = List.of("Glad", "Roach", "Cedric", "Po");
    private static final List<String> FAKE_GENRES = List.of("jazz", "rock", "pop", "metal");
    @Override
    public List<Tracks> getTracksFiltered(TracksFilterDto tracksFilterDto) {
        Query query = new Query();

        addContainsFilter(query, "title", tracksFilterDto.getTitle());
        addContainsFilter(query, "artists", tracksFilterDto.getArtists());
        addContainsFilter(query, "album", tracksFilterDto.getAlbum());
        addContainsFilter(query, "albumArtist", tracksFilterDto.getAlbumArtist());

        tracksFilterDto.getGenre()
                .filter(genre -> !genre.isBlank())
                .ifPresent(genre -> query.addCriteria(Criteria.where("genres").is(genre.toLowerCase(Locale.ROOT))));

        tracksFilterDto.getUpdatedSince()
                .ifPresent(since -> query.addCriteria(Criteria.where("updatedAt").gte(since)));

        query.with(PageRequest.of(
                tracksFilterDto.getPage().orElse(0),
                tracksFilterDto.getPageNbLimit().orElse(100),
                Sort.by("title")));

        return mongoTemplate.find(query, Tracks.class);
    }

    private void addContainsFilter(Query query, String field, Optional<String> value) {
        value.filter(text -> !text.isBlank())
                .ifPresent(text -> query.addCriteria(Criteria.where(field).regex(Pattern.quote(text), "i")));
    }

    @Override
    public Tracks getTrackById(UUID id) throws DocumentNotFoundException {
        return tracksRepository.findById(id).orElseThrow(DocumentNotFoundException::new);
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
    @Override
    public Tracks createFakeTrack() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        String suffix = UUID.randomUUID().toString().substring(0, 8); // title must be unique

        Tracks track = new Tracks();
        track.setId(UUID.randomUUID());
        track.setTitle("Fake Track " + suffix);
        track.setPath("fake/" + suffix + ".mp3");
        track.setLength(random.nextLong(60, 480));
        track.setArtists(List.of(FAKE_ARTISTS.get(random.nextInt(FAKE_ARTISTS.size()))));
        track.setAlbum("Fake Album " + random.nextInt(1, 20));
        track.setAlbumArtist(track.getArtists().get(0));
        track.setComposer("Fake Composer " + random.nextInt(1, 10));
        track.setDate(new Date());
        track.setGenres(List.of(FAKE_GENRES.get(random.nextInt(FAKE_GENRES.size()))));
        track.setTrackNumber(random.nextInt(1, 15));
        track.setDiscNumber(random.nextInt(1, 3));
        track.setComment("Generated for testing");
        track.setUpdatedAt(new Date());
        track.setDeleted(false);

        return tracksRepository.save(track);
    }
}
