package com.lefredy.lestounes.dtos.user;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.util.Date;
import java.util.Optional;

public class TracksFilterDto {
    Optional<@Size(max = 100) String> genre = Optional.empty();
    Optional<@Size(max = 150) String> title = Optional.empty();
    Optional<@Size(max = 100) String> album = Optional.empty();
    Optional<@Size(max = 150) String> artists = Optional.empty();
    Optional<@Size(max = 150) String> albumArtist = Optional.empty();
    Optional<@Min(0) Integer> page = Optional.empty();
    Optional<@Min(1) @Max(1000) Integer> pageNbLimit = Optional.empty();
    Optional<Date> updatedSince = Optional.empty();

    public Optional<String> getGenre() {
        return genre;
    }

    public void setGenre(Optional<String> genre) {
        this.genre = genre;
    }

    public Optional<String> getTitle() {
        return title;
    }

    public void setTitle(Optional<String> title) {
        this.title = title;
    }

    public Optional<String> getAlbum() {
        return album;
    }

    public void setAlbum(Optional<String> album) {
        this.album = album;
    }

    public Optional<String> getArtists() {
        return artists;
    }

    public void setArtists(Optional<String> artists) {
        this.artists = artists;
    }

    public Optional<Integer> getPage() {
        return page;
    }

    public void setPage(Optional<Integer> page) {
        this.page = page;
    }

    public Optional<String> getAlbumArtist() {
        return albumArtist;
    }

    public void setAlbumArtist(Optional<String> albumArtist) {
        this.albumArtist = albumArtist;
    }

    public Optional<Date> getUpdatedSince() {
        return updatedSince;
    }

    public void setUpdatedSince(Optional<Date> updatedSince) {
        this.updatedSince = updatedSince;
    }

    public Optional<Integer> getPageNbLimit() {
        return pageNbLimit;
    }

    public void setPageNbLimit(Optional<Integer> pageNbLimit) {
        this.pageNbLimit = pageNbLimit;
    }
}
