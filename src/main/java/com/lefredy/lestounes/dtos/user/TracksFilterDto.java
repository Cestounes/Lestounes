package com.lefredy.lestounes.dtos.user;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class TracksFilterDto {
    @Size(max=100)
    String genre;
    @Size(max=150)
    String title;
    @Size(max=100)
    String album;
    @Size(max=200)
    String artists;
    @Size(max=200)
    String albumArtist;
    @Min(0)
    Integer page = 0;
    @Max(1000)
    @Min(1)
    Integer pageNbLimit = 100;
    Date updatedAt;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    Date updatedSince;

    public String getGenre() {
        return genre;
    }

    public String getTitle() {
        return title;
    }

    public String getAlbum() {
        return album;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public void setArtists(String artists) {
        this.artists = artists;
    }

    public void setAlbumArtist(String albumArtist) {
        this.albumArtist = albumArtist;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public void setPageNbLimit(Integer pageNbLimit) {
        this.pageNbLimit = pageNbLimit;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getArtists() {
        return artists;
    }

    public String getAlbumArtist() {
        return albumArtist;
    }

    public int getPage() {
        return page;
    }

    public int getPageNbLimit() {
        return pageNbLimit;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public Date getUpdatedSince() {
        return updatedSince;
    }

    public void setUpdatedSince(Date updatedSince) {
        this.updatedSince = updatedSince;
    }
}
