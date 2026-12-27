package com.seatsync.core.theatre.service;

import com.seatsync.core.theatre.dto.TheatreRequest;
import com.seatsync.core.theatre.dto.TheatreResponse;
import com.seatsync.core.theatre.entity.Theatre;
import com.seatsync.core.theatre.repository.TheatreRepository;

import com.seatsync.core.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TheatreService {

    private final TheatreRepository theatreRepository;

    // CREATE THEATRE
    public TheatreResponse createTheatre(TheatreRequest request) {

        Theatre theatre = new Theatre();

        theatre.setName(request.getName());
        theatre.setLocation(request.getLocation());
        theatre.setCity(request.getCity());

        Theatre savedTheatre = theatreRepository.save(theatre);

        return toResponse(savedTheatre);
    }

    // UPDATE THEATRE
    @Transactional
    public TheatreResponse updateTheatre(Long id, TheatreRequest request) {

        Theatre theatre = theatreRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Theatre not found with id: " + id));

        // TODO: Check existing shows when ShowRepository is implemented.

        theatre.setName(request.getName());
        theatre.setLocation(request.getLocation());
        theatre.setCity(request.getCity());

        Theatre updatedTheatre = theatreRepository.save(theatre);

        return toResponse(updatedTheatre);
    }

    // CONVERT TO RESPONSE
    private TheatreResponse toResponse(Theatre theatre) {

        return new TheatreResponse(
                theatre.getId(),
                theatre.getName(),
                theatre.getLocation(),
                theatre.getCity()
        );
    }
}