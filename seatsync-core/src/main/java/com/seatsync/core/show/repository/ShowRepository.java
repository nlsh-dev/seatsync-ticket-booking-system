package com.seatsync.core.show.repository;

import com.seatsync.core.show.entity.Show;
import com.seatsync.core.show.entity.PublicationStatus;

import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface ShowRepository extends JpaRepository<Show, Long> {

    // FIND SHOW WITH LOCK
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Show> findLockedById(Long id);


    // CHECK MOVIE EXISTS IN SHOWS
    boolean existsByMovieId(Long movieId);


    // CHECK THEATRE EXISTS IN SHOWS
    boolean existsByTheatreId(Long theatreId);


    // CHECK OVERLAPPING SHOWS
    boolean existsByTheatreIdAndStartTimeLessThanAndEndTimeGreaterThan(
            Long theatreId,
            Instant end,
            Instant start
    );


    // FIND FUTURE READY SHOWS
    List<Show> findByMovieIdAndPublicationStatusAndStartTimeAfterOrderByStartTimeAsc(
            Long movieId,
            PublicationStatus status,
            Instant now
    );
}