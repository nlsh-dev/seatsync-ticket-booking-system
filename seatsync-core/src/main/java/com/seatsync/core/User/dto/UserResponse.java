package com.seatsync.core.User.dto;

import com.seatsync.core.User.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class UserResponse {

    private final Long id;
    private final String name;
    private final String email;
    private final Role role;
    private final Instant createdAt;
}