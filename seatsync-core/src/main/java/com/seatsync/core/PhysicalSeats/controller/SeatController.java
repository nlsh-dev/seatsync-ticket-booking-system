package com.seatsync.core.PhysicalSeats.controller;


import com.seatsync.core.PhysicalSeats.dto.SeatBatchRequest;
import com.seatsync.core.PhysicalSeats.dto.SeatResponse;
import com.seatsync.core.PhysicalSeats.service.SeatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theatres")
@RequiredArgsConstructor
public class SeatController {

    private final SeatService seatService;

    // ADD SEATS
    @PostMapping("/{theatreId}/seats")
    public ResponseEntity<List<SeatResponse>> addSeats(
            @PathVariable Long theatreId,
            @Valid @RequestBody SeatBatchRequest request) {

        List<SeatResponse> response =
                seatService.addSeats(theatreId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // GET SEATS
    @GetMapping("/{theatreId}/seats")
    public ResponseEntity<List<SeatResponse>> getSeats(
            @PathVariable Long theatreId) {

        List<SeatResponse> response =
                seatService.getSeats(theatreId);

        return ResponseEntity.ok(response);
    }
}