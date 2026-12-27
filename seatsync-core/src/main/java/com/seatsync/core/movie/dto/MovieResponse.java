package com.seatsync.core.movie.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MovieResponse {

    private final Long id;
    private final String title;
    private final String description;
    private final String language;
    private final String genre;
    private final Integer durationMinutes;
    private final String posterUrl;
}