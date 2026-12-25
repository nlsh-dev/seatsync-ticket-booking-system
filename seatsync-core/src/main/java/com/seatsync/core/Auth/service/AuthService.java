package com.seatsync.core.Auth.service;

import com.seatsync.core.Auth.dto.AuthResponse;
import com.seatsync.core.Auth.dto.LoginRequest;
import com.seatsync.core.User.dto.UserRequest;
import com.seatsync.core.User.dto.UserResponse;
import com.seatsync.core.User.entity.User;
import com.seatsync.core.User.entity.Role;
import com.seatsync.core.User.repository.UserRepository;
import com.seatsync.core.User.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Locale;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;







    public UserResponse register(UserRequest request) {

        String email = request.getEmail().trim()
                .toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Email already registered"
            );
        }

        if (request.getPassword()
                .getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Password is too long");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(email);

        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );
        user.setRole(Role.CUSTOMER);
        user.setCreatedAt(Instant.now());

        User savedUser = userRepository.save(user);

        return userService.toResponse(savedUser);
    }




    public AuthResponse login(LoginRequest request) {


        throw new UnsupportedOperationException(
                "Login not completed yet"
        );
    }
}