package com.xyz.moviebooker.catalog.repo;

import com.xyz.moviebooker.catalog.domain.Show; import org.springframework.data.jpa.repository.JpaRepository; import java.time.Instant; import java.util.*; public interface ShowRepository extends JpaRepository<Show,UUID>{ List<Show> findByStartTimeBetween(Instant from, Instant to); List<Show> findByMovieIdAndStartTimeBetween(UUID movieId, Instant from, Instant to); }
