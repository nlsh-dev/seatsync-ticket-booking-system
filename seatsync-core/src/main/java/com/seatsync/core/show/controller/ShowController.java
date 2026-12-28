package com.seatsync.core.show.controller;

import com.seatsync.core.show.dto.ShowRequest;
import com.seatsync.core.show.dto.ShowResponse;

import com.seatsync.core.show.service.ShowService;

import lombok.RequiredArgsConstructor;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ShowController {

    private final ShowService showService;


    // CREATE SHOW
    @PostMapping("/shows")
    public ResponseEntity<ShowResponse> createShow(

            @Valid @RequestBody ShowRequest request) {

        ShowResponse response =
                showService.createShow(request);

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(response);
    }


    // GET SHOWS BY MOVIE ID
    @GetMapping("/movies/{movieId}/shows")
    public ResponseEntity<List<ShowResponse>> getShowsByMovie(

            @PathVariable Long movieId) {

        List<ShowResponse> response =
                showService.getShowsByMovie(movieId);

        return ResponseEntity.ok(response);
    }
}