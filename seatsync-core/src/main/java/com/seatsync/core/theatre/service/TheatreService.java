package com.seatsync.core.theatre.service;

import com.seatsync.core.theatre.dto.TheatreRequest;
import com.seatsync.core.theatre.dto.TheatreResponse;
import com.seatsync.core.theatre.entity.Theatre;
import com.seatsync.core.theatre.repository.TheatreRepository;

import com.seatsync.core.show.repository.ShowRepository;
import com.seatsync.core.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TheatreService {

    private final TheatreRepository theatreRepository;
    private final ShowRepository showRepository;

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

        // CHECK WHETHER THEATRE DETAILS ARE CHANGED
        boolean detailsChanged =
                !Objects.equals(theatre.getName(), request.getName())
                        || !Objects.equals(theatre.getLocation(), request.getLocation())
                        || !Objects.equals(theatre.getCity(), request.getCity());

        // PREVENT CHANGES IF SHOWS EXIST
        if (detailsChanged && showRepository.existsByTheatreId(id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Theatre details cannot be changed when shows exist"
            );
        }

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