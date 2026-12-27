package com.seatsync.core.theatre.controller;

import com.seatsync.core.theatre.dto.TheatreRequest;
import com.seatsync.core.theatre.dto.TheatreResponse;
import com.seatsync.core.theatre.service.TheatreService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/theatres")
@RequiredArgsConstructor
public class TheatreController {

    private final TheatreService theatreService;

    // CREATE THEATRE
    @PostMapping
    public ResponseEntity<TheatreResponse> createTheatre(
            @Valid @RequestBody TheatreRequest request) {

        TheatreResponse response = theatreService.createTheatre(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // UPDATE THEATRE
    @PutMapping("/{id}")
    public ResponseEntity<TheatreResponse> updateTheatre(
            @PathVariable Long id,
            @Valid @RequestBody TheatreRequest request) {

        TheatreResponse response = theatreService.updateTheatre(id, request);

        return ResponseEntity.ok(response);
    }
}