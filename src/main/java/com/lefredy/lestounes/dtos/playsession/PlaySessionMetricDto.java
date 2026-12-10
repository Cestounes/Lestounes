package com.lefredy.lestounes.dtos.playsession;

import com.lefredy.lestounes.constants.eMediaStartAction;
import com.lefredy.lestounes.constants.eMediaStopAction;
import jakarta.validation.constraints.*;

import java.util.Date;
import java.util.UUID;

public record PlaySessionMetricDto(
        @NotNull UUID trackId,
        @Size(min = 3,max = 300)
        @NotBlank String trackPath,
        @NotNull @Max(Long.MAX_VALUE) @PositiveOrZero Long startMs,
        @NotNull @Max(Long.MAX_VALUE) @PositiveOrZero Long endMs,
        @NotNull eMediaStartAction startAction,
        @NotNull eMediaStopAction stopAction,
        @NotNull Date timestamp
) {
}