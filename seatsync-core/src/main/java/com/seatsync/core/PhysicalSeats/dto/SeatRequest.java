package com.seatsync.core.PhysicalSeats.dto;

import com.seatsync.core.PhysicalSeats.entity.SeatType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class SeatRequest {

    @NotBlank
    @Size(max = 20)
    private String seatNumber;

    @NotNull
    private SeatType seatType;
}