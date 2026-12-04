package com.lefredy.lestounes.dtos.user;

import com.lefredy.lestounes.constants.eRequestTrackType;
import jakarta.validation.constraints.Size;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;

public class CreateTrackRequestDto {
    private EnumSet<eRequestTrackType> type;
    @Size(max=200)
    private String url;
    private Boolean useMusicnn;
    private Optional<String> setTitle = Optional.empty();
    private Optional<List<String>> setArtists = Optional.empty();
    private Optional<String> setAlbumArtist = Optional.empty();
    private Optional<String> setAlbum = Optional.empty();
    private Optional<Integer> setTrackNumber = Optional.empty();
    private Optional<List<String>> setGenres = Optional.empty();
    private Optional<Short> setYear = Optional.empty();

    public EnumSet<eRequestTrackType> getType() {
        return type;
    }

    public void setType(EnumSet<eRequestTrackType> type) {
        this.type = type;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Boolean getUseMusicnn() {
        return useMusicnn;
    }

    public void setUseMusicnn(Boolean useMusicnn) {
        this.useMusicnn = useMusicnn;
    }

    public Optional<String> getSetTitle() {
        return setTitle;
    }

    public void setSetTitle(Optional<String> setTitle) {
        this.setTitle = setTitle;
    }

    public Optional<List<String>> getSetArtists() {
        return setArtists;
    }

    public void setSetArtists(Optional<List<String>> setArtists) {
        this.setArtists = setArtists;
    }

    public Optional<String> getSetAlbumArtist() {
        return setAlbumArtist;
    }

    public void setSetAlbumArtist(Optional<String> setAlbumArtist) {
        this.setAlbumArtist = setAlbumArtist;
    }

    public Optional<String> getSetAlbum() {
        return setAlbum;
    }

    public void setSetAlbum(Optional<String> setAlbum) {
        this.setAlbum = setAlbum;
    }

    public Optional<Integer> getSetTrackNumber() {
        return setTrackNumber;
    }

    public void setSetTrackNumber(Optional<Integer> setTrackNumber) {
        this.setTrackNumber = setTrackNumber;
    }

    public Optional<List<String>> getSetGenres() {
        return setGenres;
    }

    public void setSetGenres(Optional<List<String>> setGenres) {
        this.setGenres = setGenres;
    }

    public Optional<Short> getSetYear() {
        return setYear;
    }

    public void setSetYear(Optional<Short> setYear) {
        this.setYear = setYear;
    }
}
