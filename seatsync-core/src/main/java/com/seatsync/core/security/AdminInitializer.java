package com.seatsync.core.security;

import com.seatsync.core.User.entity.Role;
import com.seatsync.core.User.entity.User;
import com.seatsync.core.User.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Locale;
import java.util.Optional;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${seatsync.admin.enabled:false}")
    private boolean enabled;

    @Value("${seatsync.admin.email:}")
    private String adminEmail;

    @Value("${seatsync.admin.password:}")
    private String adminPassword;


    @Override
    public void run(ApplicationArguments args) {

        // Skip admin creation if disabled
        if (!enabled) {
            return;
        }

        String email = adminEmail.trim()
                .toLowerCase(Locale.ROOT);

        // Validate administrator credentials
        if (email.isBlank()
                || adminPassword.isBlank()
                || adminPassword.length() < 8
                || adminPassword.getBytes(StandardCharsets.UTF_8).length > 72) {

            throw new IllegalStateException(
                    "Invalid admin configuration"
            );
        }

        // Prevent duplicate administrative accounts
        Optional<User> existingUser =
                userRepository.findByEmail(email);

        if (existingUser.isPresent()) {

            if (existingUser.get().getRole() != Role.ADMIN) {
                throw new IllegalStateException(
                        "Admin email belongs to an existing customer"
                );
            }

            return;
        }

        // Create administrator entity
        User admin = new User();

        admin.setName("SeatSync Admin");
        admin.setEmail(email);
        admin.setPasswordHash(
                passwordEncoder.encode(adminPassword)
        );
        admin.setRole(Role.ADMIN);
        admin.setCreatedAt(Instant.now());

        // Save administrator into MySQL
        userRepository.save(admin);
    }
}