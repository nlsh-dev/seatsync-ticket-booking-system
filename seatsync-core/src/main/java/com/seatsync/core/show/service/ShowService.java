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

        show.setMovieId(movie.getId());

        show.setTheatreId(theatre.getId());

        show.setStartTime(startTime);

        show.setEndTime(endTime);

        show.setPublicationStatus(
                PublicationStatus.PENDING
        );


        // 8. Save show
        Show savedShow = showRepository.save(show);


        // 9. Convert and return
        return toResponse(
                savedShow,
                movie,
                theatre
        );
    }


    // GET FUTURE READY SHOWS BY MOVIE
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByMovie(Long movieId) {

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Movie not found with id: " + movieId
                ));


        List<Show> shows = showRepository
                .findByMovieIdAndPublicationStatusAndStartTimeAfterOrderByStartTimeAsc(
                        movieId,
                        PublicationStatus.READY,
                        Instant.now()
                );


        return shows.stream()
                .map(show -> {

                    Theatre theatre = theatreRepository
                            .findById(show.getTheatreId())
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Theatre not found with id: "
                                                    + show.getTheatreId()
                                    )
                            );

                    return toResponse(
                            show,
                            movie,
                            theatre
                    );

                })
                .toList();
    }


    // CONVERT TO RESPONSE
    private ShowResponse toResponse(
            Show show,
            Movie movie,
            Theatre theatre) {

        return new ShowResponse(

                show.getId(),

                movie.getId(),

                movie.getTitle(),

                theatre.getId(),

                theatre.getName(),

                show.getStartTime(),

                show.getEndTime(),

                show.getPublicationStatus()

        );
    }
}