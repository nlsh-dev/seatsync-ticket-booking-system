package com.seatsync.core.client.dto;

import lombok.Getter;
import lombok.AllArgsConstructor;

@Getter
@AllArgsConstructor
public class InventorySeatRequest {

    private final Long seatId;

    private final String label;
}