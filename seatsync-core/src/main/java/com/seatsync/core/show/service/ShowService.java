package com.seatsync.core.show.service;

import com.seatsync.core.show.dto.ShowRequest;
import com.seatsync.core.show.dto.ShowResponse;

import com.seatsync.core.show.entity.Show;
import com.seatsync.core.show.entity.PublicationStatus;

import com.seatsync.core.show.repository.ShowRepository;

import com.seatsync.core.movie.entity.Movie;
import com.seatsync.core.movie.repository.MovieRepository;

import com.seatsync.core.theatre.entity.Theatre;
import com.seatsync.core.theatre.repository.TheatreRepository;

import com.seatsync.core.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;

    // CREATE SHOW
    @Transactional
    public ShowResponse createShow(ShowRequest request) {

        // 1. Find and lock movie
        Movie movie = movieRepository.findLockedById(
                request.getMovieId()
        ).orElseThrow(() -> new ResourceNotFoundException(
                "Movie not found with id: " + request.getMovieId()
        ));

        // 2. Find and lock theatre
        Theatre theatre = theatreRepository.findByIdForUpdate(
                request.getTheatreId()
        ).orElseThrow(() -> new ResourceNotFoundException(
                "Theatre not found with id: " + request.getTheatreId()
        ));

        // 3. Get start time
        Instant startTime = request.getStartTime();

        // 4. Check future time
        if (!startTime.isAfter(Instant.now())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Show start time must be in the future"
            );
        }

        // 5. Calculate end time
        Instant endTime = startTime.plus(
                movie.getDuration(),
                ChronoUnit.MINUTES
        );

        // 6. Check overlapping shows
        boolean overlap = showRepository
                .existsByTheatreIdAndStartTimeLessThanAndEndTimeGreaterThan(
                        theatre.getId(),
                        endTime,
                        startTime
                );

        if (overlap) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Another show is already scheduled during this time"
            );
        }

        // 7. Create show
        Show show = new Show();

        show.setMovie(movie);
        show.setTheatre(theatre);

        show.setStartTime(startTime);
        show.setEndTime(endTime);

        show.setPublicationStatus(
                PublicationStatus.PENDING
        );

        // 8. Save show
        Show savedShow = showRepository.save(show);

        // 9. Convert to response
        return toResponse(savedShow);
    }

    // GET FUTURE READY SHOWS BY MOVIE
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByMovie(Long movieId) {

        // 1. Check whether movie exists
        if (!movieRepository.existsById(movieId)) {

            throw new ResourceNotFoundException(
                    "Movie not found with id: " + movieId
            );
        }

        // 2. Find future READY shows
        List<Show> shows = showRepository
                .findByMovieIdAndPublicationStatusAndStartTimeAfterOrderByStartTimeAsc(
                        movieId,
                        PublicationStatus.READY,
                        Instant.now()
                );

        // 3. Convert shows into responses
        return shows.stream()
                .map(this::toResponse)
                .toList();
    }

    // CONVERT TO RESPONSE
    private ShowResponse toResponse(Show show) {

        return new ShowResponse(
                show.getId(),

                show.getMovie().getId(),
                show.getMovie().getTitle(),

                show.getTheatre().getId(),
                show.getTheatre().getName(),

                show.getStartTime(),
                show.getEndTime(),

                show.getPublicationStatus()
        );
    }
}