package com.lefredy.lestounes.dtos.user;

import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public class PlaylistsDto {

    @NotNull
    private String name;
    @NotNull
    private List<UUID> tracks;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    Date updatedSince;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<UUID> getTracks() {
        return tracks;
    }

    public void setTracks(List<UUID> tracks) {
        this.tracks = tracks;
    }

    public Date getUpdatedSince() {
        return updatedSince;
    }

    public void setUpdatedSince(Date updatedSince) {
        this.updatedSince = updatedSince;
    }
}
