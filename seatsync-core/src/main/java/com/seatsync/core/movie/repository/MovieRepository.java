package com.seatsync.core.movie.repository;

import com.seatsync.core.movie.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie,  Long> {


}
