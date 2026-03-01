package com.xyz.moviebooker.booking.repo;

import com.xyz.moviebooker.booking.domain.BookingSeat; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*; public interface BookingSeatRepository extends JpaRepository<BookingSeat,UUID>{ List<BookingSeat> findByBookingId(UUID bookingId); void deleteByBookingId(UUID bookingId); }
