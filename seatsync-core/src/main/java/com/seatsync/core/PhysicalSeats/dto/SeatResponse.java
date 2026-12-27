package com.seatsync.core.PhysicalSeats.dto;



import com.seatsync.core.PhysicalSeats.entity.SeatType;

import lombok.Getter;
import lombok.AllArgsConstructor;

@Getter
@AllArgsConstructor
public class SeatResponse {

    private final Long id;
    private final Long theatreId;
    private final String seatNumber;
    private final SeatType seatType;
}