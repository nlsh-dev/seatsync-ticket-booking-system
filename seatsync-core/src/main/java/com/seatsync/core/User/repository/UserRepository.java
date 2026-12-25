package com.seatsync.core.User.repository;

import com.seatsync.core.User.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User ,Long > {

    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);





}
