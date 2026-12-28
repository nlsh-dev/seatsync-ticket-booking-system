package com.seatsync.core.movie.service;

import com.seatsync.core.movie.dto.MovieRequest;
import com.seatsync.core.movie.dto.MovieResponse;
import com.seatsync.core.movie.entity.Movie;
import com.seatsync.core.movie.repository.MovieRepository;

import com.seatsync.core.show.repository.ShowRepository;
import com.seatsync.core.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;

    // CREATE MOVIE
    public MovieResponse createMovie(MovieRequest request) {

        Movie movie = new Movie();

        movie.setTitle(request.getTitle());
        movie.setDescription(request.getDescription());
        movie.setGenre(request.getGenre());
        movie.setDuration(request.getDurationMinutes());
        movie.setLanguage(request.getLanguage());
        movie.setPosturl(request.getPosterUrl());

        Movie savedMovie = movieRepository.save(movie);

        return toResponse(savedMovie);
    }

    // UPDATE MOVIE
    @Transactional
    public MovieResponse updateMovie(Long id, MovieRequest request) {

        Movie movie = movieRepository.findLockedById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Movie not found with id: " + id));

        // PREVENT DURATION CHANGE IF SHOWS EXIST
        if (!Objects.equals(movie.getDuration(), request.getDurationMinutes())
                && showRepository.existsByMovieId(id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Movie duration cannot be changed when shows already exist"
            );
        }

        movie.setTitle(request.getTitle());
        movie.setDescription(request.getDescription());
        movie.setGenre(request.getGenre());
        movie.setDuration(request.getDurationMinutes());
        movie.setLanguage(request.getLanguage());
        movie.setPosturl(request.getPosterUrl());

        Movie updatedMovie = movieRepository.save(movie);

        return toResponse(updatedMovie);
    }

    // GET MOVIE BY ID
    public MovieResponse getMovie(Long id) {

        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Movie not found with id: " + id));

        return toResponse(movie);
    }

    // GET ALL MOVIES
    public List<MovieResponse> getMovies() {

        return movieRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // CONVERT TO RESPONSE
    private MovieResponse toResponse(Movie movie) {

        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getLanguage(),
                movie.getGenre(),
                movie.getDuration(),
                movie.getPosturl()
        );
    }
}