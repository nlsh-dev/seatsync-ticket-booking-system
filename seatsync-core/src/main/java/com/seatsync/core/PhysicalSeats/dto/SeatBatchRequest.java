package com.seatsync.core.PhysicalSeats.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class SeatBatchRequest {

    @NotEmpty
    private List<@NotNull @Valid SeatRequest> seats;
}