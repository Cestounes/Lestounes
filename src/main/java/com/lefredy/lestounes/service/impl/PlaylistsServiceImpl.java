package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.user.PlaylistsDto;
import com.lefredy.lestounes.dtos.user.PlaylistsFilterDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.PlaylistsRepository;
import com.lefredy.lestounes.schemas.Playlists;
import com.lefredy.lestounes.service.PlaylistsService;
import com.lefredy.lestounes.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
public class PlaylistsServiceImpl implements PlaylistsService {

    private final PlaylistsRepository playlistsRepository;
    private final UserService userService;
    private final MongoTemplate mongoTemplate;

    public PlaylistsServiceImpl(PlaylistsRepository playlistsRepository, UserService userService, MongoTemplate mongoTemplate) {
        this.playlistsRepository = playlistsRepository;
        this.userService = userService;
        this.mongoTemplate = mongoTemplate;
    }


    @Override
    public List<Playlists> getPlaylist() throws DocumentNotFoundException {
        return playlistsRepository.findAll();
    }

    @Override
    public Playlists getPlaylistsById(UUID id) throws DocumentNotFoundException {
        return playlistsRepository.findById(id).orElseThrow(() -> new DocumentNotFoundException("Playlist not found"));
    }

    @Override
    public Playlists createPlaylist(PlaylistsDto playlistDto, String username) throws DocumentNotFoundException {
        Playlists playlist = new Playlists(playlistDto);
        playlist.setUser(userService.getByUsername(username));
        return playlistsRepository.save(playlist);
    }

    @Override
    public Playlists updatePlaylistById(UUID id, PlaylistsDto playlistsDto, String username) throws DocumentNotFoundException {
        Playlists playlist = getPlaylistsById(id);
        if (playlist.getUser() == null || !playlist.getUser().getUsername().equals(username)) {
            throw new AccessDeniedException("You do not have this playlist");
        }
        playlist.setName(playlistsDto.getName());
        playlist.setTracks(playlistsDto.getTracks());
        playlist.setUpdatedAt(new Date());
        return playlistsRepository.save(playlist);
    }

    @Override
    public void deletePlaylistsById(UUID id, String username) throws DocumentNotFoundException {
        Playlists playlist = getPlaylistsById(id);
        if (playlist.getUser() == null || !playlist.getUser().getUsername().equals(username)) {
            throw new AccessDeniedException("You do not have this playlist");
        }
        playlistsRepository.deleteById(id);
    }

    @Override
    public void adminDeletePlaylistsById(UUID id) throws DocumentNotFoundException {
        if (!playlistsRepository.existsById(id)) {
            throw new DocumentNotFoundException("Playlist to delete was not found");
        }
        playlistsRepository.deleteById(id);
    }

    @Override
    public Playlists adminUpdatePlaylistsById(UUID id, PlaylistsDto playlistsDto) throws DocumentNotFoundException {
        Playlists playlist = getPlaylistsById(id);
        playlist.setName(playlistsDto.getName());
        playlist.setTracks(playlistsDto.getTracks());
        playlist.setUpdatedAt(new Date());
        return playlistsRepository.save(playlist);
    }

    @Override
    public List<Playlists> getPlaylistsFiltered(PlaylistsFilterDto playlistsFilterDto) {
        Query query = new Query();

        if (playlistsFilterDto.getName() != null && !playlistsFilterDto.getName().isBlank()) {
            query.addCriteria(Criteria.where("name").regex(Pattern.quote(playlistsFilterDto.getName()), "i"));
        }
        if (playlistsFilterDto.getTracks() != null && !playlistsFilterDto.getTracks().isEmpty()) {
            query.addCriteria(Criteria.where("tracks").all(playlistsFilterDto.getTracks()));
        }
        if (playlistsFilterDto.getUpdatedSince() != null) {
            query.addCriteria(Criteria.where("updatedAt").gte(playlistsFilterDto.getUpdatedSince()));
        }

        query.with(Sort.by("name"));
        return mongoTemplate.find(query, Playlists.class);
    }

}
