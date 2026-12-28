package com.seatsync.core.PhysicalSeats.service;

import com.seatsync.core.PhysicalSeats.dto.SeatBatchRequest;
import com.seatsync.core.PhysicalSeats.dto.SeatRequest;
import com.seatsync.core.PhysicalSeats.dto.SeatResponse;
import com.seatsync.core.PhysicalSeats.entity.Seat;
import com.seatsync.core.PhysicalSeats.repository.SeatRepository;

import com.seatsync.core.theatre.entity.Theatre;
import com.seatsync.core.theatre.repository.TheatreRepository;
import com.seatsync.core.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;
    private final TheatreRepository theatreRepository;

    // ADD SEATS
    @Transactional
    public List<SeatResponse> addSeats(
            Long theatreId,
            SeatBatchRequest request) {

        Theatre theatre = theatreRepository.findByIdForUpdate(theatreId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Theatre not found with id: " + theatreId));

        List<Seat> seats = new ArrayList<>();
        Set<String> seatNumbers = new HashSet<>();

        for (SeatRequest seatRequest : request.getSeats()) {

            String seatNumber = seatRequest.getSeatNumber()
                    .trim()
                    .toUpperCase(Locale.ROOT);

            // CHECK DUPLICATES IN REQUEST
            if (!seatNumbers.add(seatNumber)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Duplicate seat number: " + seatNumber);
            }

            // CHECK DUPLICATES IN DATABASE
            if (seatRepository.existsByTheatreIdAndSeatNumber(
                    theatreId, seatNumber)) {

                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Seat already exists: " + seatNumber);
            }

            // CREATE SEAT
            Seat seat = new Seat();

            seat.setTheatre(theatre);
            seat.setSeatNumber(seatNumber);
            seat.setSeatType(seatRequest.getSeatType());

            seats.add(seat);
        }

        List<Seat> savedSeats = seatRepository.saveAll(seats);

        return savedSeats.stream()
                .map(this::toResponse)
                .toList();
    }

    // GET SEATS BY THEATRE ID
    @Transactional(readOnly = true)
    public List<SeatResponse> getSeats(Long theatreId) {

        if (!theatreRepository.existsById(theatreId)) {
            throw new ResourceNotFoundException(
                    "Theatre not found with id: " + theatreId);
        }

        return seatRepository.findAllByTheatreId(theatreId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // CONVERT TO RESPONSE
    private SeatResponse toResponse(Seat seat) {

        return new SeatResponse(
                seat.getId(),
                seat.getTheatre().getId(),
                seat.getSeatNumber(),
                seat.getSeatType()
        );
    }
}