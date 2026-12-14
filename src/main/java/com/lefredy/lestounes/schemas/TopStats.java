package com.lefredy.lestounes.schemas;

import com.lefredy.lestounes.schemas.fields.Album;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;
import java.util.UUID;


@Document
public class TopStats {
@Id
private UUID id;
@DBRef
private List<Tracks> top10Track;
private List<String> top10Artist;
private List<Album> top10Albums;
private List<String> top10Genre;
private Date timestamp;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public List<Tracks> getTop10Tracks() {
        return top10Track;
    }

    public void setTop10Tracks(List<Tracks> top10Track) {
        this.top10Track = top10Track;
    }

    public List<String> getTop10Artist() {
        return top10Artist;
    }

    public void setTop10Artist(List<String> top10Artist) {
        this.top10Artist = top10Artist;
    }

    public List<Album> getTop10Albums() {
        return top10Albums;
    }

    public void setTop10Albums(List<Album> top10Albums) {
        this.top10Albums = top10Albums;
    }

    public List<String> getTop10Genre() {
        return top10Genre;
    }

    public void setTop10Genre(List<String> top10Genre) {
        this.top10Genre = top10Genre;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }
}
