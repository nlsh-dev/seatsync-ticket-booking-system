package com.seatsync.core.movie.repository;

import com.seatsync.core.movie.entity.Movie;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie,  Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Movie> findLockedById(Long id);

}
