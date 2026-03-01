package com.xyz.moviebooker.partner.repo;

import com.xyz.moviebooker.partner.domain.Screen; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*; public interface ScreenRepository extends JpaRepository<Screen,UUID>{ List<Screen> findByTheatreId(UUID theatreId); }
