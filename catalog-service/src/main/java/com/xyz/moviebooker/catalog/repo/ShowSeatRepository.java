package com.xyz.moviebooker.catalog.repo;

import com.xyz.moviebooker.catalog.domain.ShowSeat; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*; public interface ShowSeatRepository extends JpaRepository<ShowSeat,UUID>{ List<ShowSeat> findByShowId(UUID showId); Optional<ShowSeat> findByShowIdAndSeatId(UUID showId, UUID seatId); long countByShowIdAndSeatStatus(UUID showId,String status); }
