package com.seatsync.core.theatre.dto;

import lombok.Getter;
import lombok.AllArgsConstructor;

@Getter
@AllArgsConstructor
public class TheatreResponse {

    private final Long id;
    private final String name;
    private final String location;
    private final String city;
}