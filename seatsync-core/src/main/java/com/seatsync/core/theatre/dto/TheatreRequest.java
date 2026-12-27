package com.seatsync.core.theatre.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class TheatreRequest {

    @NotBlank(message = "Theatre name is required")
    @Size(max = 150)
    private String name;

    @NotBlank(message = "Location is required")
    @Size(max = 255)
    private String location;

    @NotBlank(message = "City is required")
    @Size(max = 100)
    private String city;
}