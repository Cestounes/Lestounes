package com.lefredy.lestounes.dtos.user;

import com.lefredy.lestounes.constants.eRequestTrackType;
import jakarta.validation.constraints.*;

import java.util.List;
import java.util.Optional;

public class CreateTrackRequestDto {
    @NotNull
    private eRequestTrackType type;
    @Size(max = 200)
    @NotBlank
    private String url;
    private Boolean useMusicnn;
    @Size(max = 200)
    private String setTitle;
    @Size(max = 20)
    private List<@NotBlank @Size(max = 100) String> setArtists;
    @Size(max = 100)
    private String setAlbumArtist;
    @Size(max = 200)
    private String setAlbum;
    @Min(0)
    @Max(999)
    private Integer setTrackNumber;
    @Size(max = 10)
    private List< @NotBlank @Size(max = 50) String> setGenres;
    @Min(0)
    @Max(99)
    private Integer setDiscNumber;
    @Min(1000)
    @Max(2100)
    private Short setYear;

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

    public Optional<Integer> getSetDiscNumber() {
        return Optional.ofNullable(setDiscNumber);
    }

    public void setSetDiscNumber(Integer setDiscNumber) {
        this.setDiscNumber = setDiscNumber;
    }

    public Optional<Short> getSetYear() {
        return Optional.ofNullable(setYear);
    }

    public void setSetYear(Short setYear) {
        this.setYear = setYear;
    }
}
