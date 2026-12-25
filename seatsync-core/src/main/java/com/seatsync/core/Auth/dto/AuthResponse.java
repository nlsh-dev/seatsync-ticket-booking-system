package com.seatsync.core.Auth.dto;

import com.seatsync.core.User.dto.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class AuthResponse {

    private final String accessToken;
    private final Instant expiresAt;
    private final UserResponse user;
}