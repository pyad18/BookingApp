package com.xyz.moviebooker.booking.repo;

import com.xyz.moviebooker.booking.domain.Booking; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*; public interface BookingRepository extends JpaRepository<Booking,UUID>{ List<Booking> findByUserId(String userId); }
