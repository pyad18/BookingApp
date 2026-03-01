package com.xyz.moviebooker.partner.repo;

import com.xyz.moviebooker.partner.domain.Seat; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*; public interface SeatRepository extends JpaRepository<Seat,UUID>{ List<Seat> findByScreenId(UUID screenId); List<Seat> findByScreenIdAndActiveTrue(UUID screenId); }
