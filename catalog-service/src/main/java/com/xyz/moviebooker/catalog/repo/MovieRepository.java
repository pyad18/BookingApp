package com.xyz.moviebooker.catalog.repo;

import com.xyz.moviebooker.catalog.domain.Movie; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*; public interface MovieRepository extends JpaRepository<Movie,UUID>{ Optional<Movie> findByTitleIgnoreCase(String title); }
