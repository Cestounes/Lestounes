package com.lefredy.lestounes.schemas;

import com.lefredy.lestounes.constants.eRequestTrackType;
import com.lefredy.lestounes.dtos.user.CreateTrackRequestDto;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Document
public class TrackRequest {
    @Id
    private UUID id;
    private eRequestTrackType type;
    private String url;
    private Boolean useMusicnn = false;
    private String setTitle;
    private List<String> setArtists;
    private String setAlbumArtist;
    private String setAlbum;
    private Integer setDiscNumber;
    private Integer setTrackNumber;
    private List<String> setGenres;
    private Short setYear;

    public TrackRequest() {
    }

    public TrackRequest(CreateTrackRequestDto dto) {
        this.id = UUID.randomUUID();
        this.type = dto.getType();
        this.url = dto.getUrl();
        this.useMusicnn = Boolean.TRUE.equals(dto.getUseMusicnn());
        this.setTitle = dto.getSetTitle().orElse(null);
        this.setArtists = dto.getSetArtists().orElse(null);
        this.setAlbumArtist = dto.getSetAlbumArtist().orElse(null);
        this.setDiscNumber = dto.getSetDiscNumber().orElse(null);
        this.setAlbum = dto.getSetAlbum().orElse(null);
        this.setTrackNumber = dto.getSetTrackNumber().orElse(null);
        this.setGenres = dto.getSetGenres().orElse(null);
        this.setYear = dto.getSetYear().orElse(null);
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }

    public eRequestTrackType getType() {
        return type;
    }
    public void setType(eRequestTrackType type) {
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
        return Optional.ofNullable(setTitle);
    }
    public void setSetTitle(String setTitle) {
        this.setTitle = setTitle;
    }

    public Optional<List<String>> getSetArtists() {
        return Optional.ofNullable(setArtists);
    }
    public void setSetArtists(List<String> setArtists) {
        this.setArtists = setArtists;
    }

    public Optional<String> getSetAlbumArtist() {
        return Optional.ofNullable(setAlbumArtist);
    }
    public void setSetAlbumArtist(String setAlbumArtist) {
        this.setAlbumArtist = setAlbumArtist;
    }

    public Optional<String> getSetAlbum() {
        return Optional.ofNullable(setAlbum);
    }
    public void setSetAlbum(String setAlbum) {
        this.setAlbum = setAlbum;
    }

    public Optional<Integer> getSetDiscNumber() {
        return Optional.ofNullable(setDiscNumber);
    }

    public void setSetDiscNumber(Integer setDiscNumber) {
        this.setDiscNumber = setDiscNumber;
    }

    public Optional<Integer> getSetTrackNumber() {
        return Optional.ofNullable(setTrackNumber);
    }
    public void setSetTrackNumber(Integer setTrackNumber) {
        this.setTrackNumber = setTrackNumber;
    }

    public Optional<List<String>> getSetGenres() {
        return Optional.ofNullable(setGenres);
    }
    public void setSetGenres(List<String> setGenres) {
        this.setGenres = setGenres;
    }

    public Optional<Short> getSetYear() {
        return Optional.ofNullable(setYear);
    }
    public void setSetYear(Short setYear) {
        this.setYear = setYear;
    }
}