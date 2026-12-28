package com.seatsync.core.client.dto;

import lombok.Getter;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.List;

@Getter
@AllArgsConstructor
public class InventoryRequest {

    private final Long showId;

    private final Instant startTime;

    private final String movieTitle;

    private final String theatreName;

    private final List<InventorySeatRequest> seats;
}