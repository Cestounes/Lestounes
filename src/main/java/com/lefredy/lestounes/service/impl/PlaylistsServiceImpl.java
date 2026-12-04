package com.lefredy.lestounes.service.impl;

import com.lefredy.lestounes.dtos.user.PlaylistsDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.repository.PlaylistsRepository;
import com.lefredy.lestounes.schemas.Playlists;
import com.lefredy.lestounes.service.PlaylistsService;
import com.lefredy.lestounes.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class PlaylistsServiceImpl implements PlaylistsService {

    @Autowired
    private PlaylistsRepository playlistsRepository;
    @Autowired
    private UserService userService;

    @Override
    public List<Playlists> getPlaylist() throws DocumentNotFoundException {
        return playlistsRepository.findAll();
    }

    @Override
    public Playlists getPlaylistsById(UUID id) throws DocumentNotFoundException {
        return playlistsRepository.findById(id).orElseThrow(DocumentNotFoundException::new);
    }

    @Override
    public Playlists createPlaylist(PlaylistsDto playlistDto, String username) throws DocumentNotFoundException {
        Playlists playlist = new Playlists(playlistDto);
        playlist.setUserId(userService.getByUsername(username).getId());
        return playlistsRepository.save(playlist);
    }

    @Override
    public Playlists updatePlaylistById(UUID id, PlaylistsDto playlistsDto, String username)
            throws DocumentNotFoundException {
        Playlists playlist = getPlaylistsById(id);
        if (!userService.getByUsername(username).getId().equals(playlist.getUserId())) {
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
        if (!userService.getByUsername(username).getId().equals(playlist.getUserId())) {
            throw new AccessDeniedException("You do not have this playlist");
        }
        playlistsRepository.deleteById(id);
    }

    @Override
    public void adminDeletePlaylistsById(UUID id) throws DocumentNotFoundException {
        if (!playlistsRepository.existsById(id)) {
            throw new DocumentNotFoundException();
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

}
