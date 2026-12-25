package com.seatsync.core.User.service;

import com.seatsync.core.User.dto.UserResponse;
import com.seatsync.core.User.entity.User;
import com.seatsync.core.User.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {



    private  final UserRepository userRespository;



    public User getByEmail(String email) {
        return userRespository.findByEmail(email.trim().toLowerCase(Locale.ROOT))
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }


    public User getById(Long id) {
        return userRespository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User ID " + id + " not found"));
    }


    public UserResponse toResponse(User user) {

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}
