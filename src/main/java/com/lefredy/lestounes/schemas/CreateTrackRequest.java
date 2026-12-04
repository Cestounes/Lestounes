package com.lefredy.lestounes.schemas;

import com.lefredy.lestounes.constants.eRequestTrackType;
import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Document
public class CreateTrackRequest {
    @Id
    private UUID id;
    private EnumSet<eRequestTrackType> type;
    private String url;
    private Boolean useMusicnn;
    private Optional<String> setTitle = Optional.empty();
    private Optional<List<String>> setArtists = Optional.empty();
    private Optional<String> setAlbumArtist = Optional.empty();
    private Optional<String> setAlbum = Optional.empty();
    private Optional<Integer> setTrackNumber = Optional.empty();
    private Optional<List<String>> setGenres = Optional.empty();
    private Optional<Short> setYear = Optional.empty();

    public CreateTrackRequest() {

    }

    public CreateTrackRequest(CreateTrackRequestDto createTrackRequestDto) {
        this.id = UUID.randomUUID();
        this.type = createTrackRequestDto.getType();
        this.url = createTrackRequestDto.getUrl();
        this.useMusicnn = createTrackRequestDto.getUseMusicnn();
        this.setTitle = createTrackRequestDto.getSetTitle();
        this.setArtists = createTrackRequestDto.getSetArtists();
        this.setAlbum = createTrackRequestDto.getSetAlbum();
        this.setAlbumArtist = createTrackRequestDto.getSetAlbumArtist();
        this.setTrackNumber = createTrackRequestDto.getSetTrackNumber();
        this.setGenres = createTrackRequestDto.getSetGenres();
        this.setYear = createTrackRequestDto.getSetYear();

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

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
