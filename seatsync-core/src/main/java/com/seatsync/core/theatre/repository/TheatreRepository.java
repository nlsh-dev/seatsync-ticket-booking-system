package com.seatsync.core.theatre.repository;

import com.seatsync.core.theatre.entity.Theatre;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT t FROM Theatre t WHERE t.id = :id")
    Optional<Theatre> findByIdForUpdate(@Param("id") Long id);
}
