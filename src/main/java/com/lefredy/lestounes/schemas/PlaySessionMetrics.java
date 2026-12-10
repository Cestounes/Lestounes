package com.lefredy.lestounes.schemas;

import com.lefredy.lestounes.constants.eMediaStartAction;
import com.lefredy.lestounes.constants.eMediaStopAction;
import com.lefredy.lestounes.dtos.playsession.PlaySessionMetricDto;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.UUID;

@Document
public class PlaySessionMetrics {
    @Id
    private UUID id;
    private UUID trackId;
    private String trackPath;
    private UUID userId;
    private Long startMs;
    private Long endMs;
    private eMediaStartAction startAction;
    private eMediaStopAction stopAction;
    private Date timestamp;

    public PlaySessionMetrics() {

    }

    public PlaySessionMetrics(UUID trackId, String trackPath, Long startMs, Long endMs,
            eMediaStartAction startAction, eMediaStopAction stopAction, Date timestamp, UUID userId) {
        this.id = UUID.randomUUID();
        this.trackId = trackId;
        this.trackPath = trackPath;
        this.startMs = startMs;
        this.endMs = endMs;
        this.startAction = startAction;
        this.stopAction = stopAction;
        this.timestamp = timestamp;
        this.userId = userId;
    }

    public PlaySessionMetrics(PlaySessionMetricDto dto, UUID userId) {
        this(dto.trackId(), dto.trackPath(), dto.startMs(), dto.endMs(),
                dto.startAction(), dto.stopAction(), dto.timestamp(), userId);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getTrackId() {
        return trackId;
    }

    public void setTrackId(UUID trackId) {
        this.trackId = trackId;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public Long getStartMs() {
        return startMs;
    }

    public void setStartMs(Long startMs) {
        this.startMs = startMs;
    }

    public Long getEndMs() {
        return endMs;
    }

    public void setEndMs(Long endMs) {
        this.endMs = endMs;
    }

    public eMediaStartAction getStartAction() {
        return startAction;
    }

    public void setStartAction(eMediaStartAction startAction) {
        this.startAction = startAction;
    }

    public eMediaStopAction getStopAction() {
        return stopAction;
    }

    public void setStopAction(eMediaStopAction stopAction) {
        this.stopAction = stopAction;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timeStamp) {
        this.timestamp = timeStamp;
    }

    public String getTrackPath() {
        return trackPath;
    }

    public void setTrackPath(String trackPath) {
        this.trackPath = trackPath;
    }
}