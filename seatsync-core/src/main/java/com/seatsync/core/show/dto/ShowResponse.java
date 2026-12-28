package com.seatsync.core.show.dto;

import com.seatsync.core.show.entity.PublicationStatus;

import lombok.Getter;
import lombok.AllArgsConstructor;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class ShowResponse {

    private final Long id;

    private final Long movieId;

    private final String movieTitle;

    private final Long theatreId;

    private final String theatreName;

    private final Instant startTime;

    private final Instant endTime;

    private final PublicationStatus publicationStatus;
}