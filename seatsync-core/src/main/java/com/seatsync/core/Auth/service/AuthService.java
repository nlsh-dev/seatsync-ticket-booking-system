package com.seatsync.core.Auth.service;

import com.seatsync.core.Auth.dto.AuthResponse;
import com.seatsync.core.Auth.dto.LoginRequest;
import com.seatsync.core.User.dto.UserRequest;
import com.seatsync.core.User.dto.UserResponse;
import com.seatsync.core.User.repository.UserRepository;
import com.seatsync.core.User.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserService userService;

    public UserResponse register(UserRequest request) {

        String email = request.getEmail().trim()
                .toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Email already registered"
            );
        }

        // TODO: Validate password length in bytes
        // TODO: Hash password using PasswordEncoder
        // TODO: Create User object
        // TODO: Assign CUSTOMER role and creation timestamp
        // TODO: Save user in MySQL
        // TODO: Return UserResponse

        throw new UnsupportedOperationException(
                "Registration not completed yet"
        );
    }

    public AuthResponse login(LoginRequest request) {

        // TODO: Authenticate using AuthenticationManager
        // TODO: Retrieve User
        // TODO: Generate JWT
        // TODO: Return AuthResponse

        throw new UnsupportedOperationException(
                "Login not completed yet"
        );
    }
}