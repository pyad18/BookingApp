package com.xyz.moviebooker.partner.repo;

import com.xyz.moviebooker.partner.domain.Theatre; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*; public interface TheatreRepository extends JpaRepository<Theatre,UUID>{ List<Theatre> findByCityIgnoreCase(String city); }
