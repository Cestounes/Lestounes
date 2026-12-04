package com.lefredy.lestounes.dtos.user;

import com.lefredy.lestounes.schemas.Playlists;

import java.util.List;
import java.util.UUID;

public class PlaylistsResponseDto {

    private UUID id;
    private String name;
    private UUID userId;
    private List<UUID> tracks;

    public PlaylistsResponseDto(Playlists playlists) {
        this.id = playlists.getId();
        this.name = playlists.getName();
        this.userId = playlists.getUser() == null ? null : playlists.getUser().getId();
        this.tracks = playlists.getTracks();
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public UUID getUserId() { return userId; }
    public List<UUID> getTracks() { return tracks; }
}