package com.seatsync.core.PhysicalSeats.repository;

import com.seatsync.core.PhysicalSeats.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findAllByTheatreId(Long theatreId);

    boolean existsByTheatreIdAndSeatNumber(
            Long theatreId,
            String seatNumber
    );
}