package com.seatsync.core.movie.controller;

import com.seatsync.core.movie.dto.MovieRequest;
import com.seatsync.core.movie.dto.MovieResponse;
import com.seatsync.core.movie.service.MovieService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    // CREATE MOVIE
    @PostMapping
    public ResponseEntity<MovieResponse> createMovie(
            @Valid @RequestBody MovieRequest request) {

        MovieResponse response = movieService.createMovie(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // UPDATE MOVIE
    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody MovieRequest request) {

        MovieResponse response = movieService.updateMovie(id, request);

        return ResponseEntity.ok(response);
    }

    // GET MOVIE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> getMovie(
            @PathVariable Long id) {

        MovieResponse response = movieService.getMovie(id);

        return ResponseEntity.ok(response);
    }

    // GET ALL MOVIES
    @GetMapping
    public ResponseEntity<List<MovieResponse>> getMovies() {

        List<MovieResponse> response = movieService.getMovies();

        return ResponseEntity.ok(response);
    }
}