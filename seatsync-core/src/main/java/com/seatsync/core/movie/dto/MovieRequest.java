package com.seatsync.core.movie.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieRequest {

    @NotBlank(message = "Movie title is required")
    @Size(max = 200)
    private String title;

    private String description;

    @NotBlank(message = "Language is required")
    @Size(max = 50)
    private String language;

    @NotBlank(message = "Genre is required")
    @Size(max = 80)
    private String genre;

    @NotNull(message = "Movie duration is required")
    @Positive(message = "Duration must be greater than zero")
    private Integer durationMinutes;

    private String posterUrl;
}