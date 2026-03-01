package com.xyz.moviebooker.partner.api;

import com.xyz.moviebooker.shared.SeatDto;
import com.xyz.moviebooker.shared.TheatreDto;
import com.xyz.moviebooker.partner.api.dto.*;
import com.xyz.moviebooker.partner.common.errors.NotFoundException;
import com.xyz.moviebooker.partner.domain.*;
import com.xyz.moviebooker.partner.repo.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;

@RestController @RequestMapping("/api/b2b") @Tag(name="Partner (B2B)")
public class PartnerB2BController {
  private final TheatreRepository theatres; private final ScreenRepository screens; private final SeatRepository seats;
  public PartnerB2BController(TheatreRepository theatres, ScreenRepository screens, SeatRepository seats) {
    this.theatres=theatres; this.screens=screens; this.seats=seats;
  }

  @PostMapping("/theatres") @PreAuthorize("hasRole('PARTNER')")
  public TheatreDto createTheatre(@Valid @RequestBody CreateTheatreRequest req) {
    var t = new Theatre(UUID.randomUUID(), req.name(), req.city(), req.address(), Instant.now());
    theatres.save(t);
    return new TheatreDto(t.getId(), t.getName(), t.getCity(), t.getAddress(), null, null);
  }

  @PostMapping("/screens") @PreAuthorize("hasRole('PARTNER')")
  public TheatreDto createScreen(@Valid @RequestBody CreateScreenRequest req) {
    var t = theatres.findById(req.theatreId()).orElseThrow(() -> new NotFoundException("Theatre not found"));
    var s = new Screen(UUID.randomUUID(), t.getId(), req.name(), Instant.now());
    screens.save(s);
    return new TheatreDto(t.getId(), t.getName(), t.getCity(), t.getAddress(), s.getId(), s.getName());
  }

  @PostMapping("/seats") @PreAuthorize("hasRole('PARTNER')")
  public SeatDto createSeat(@Valid @RequestBody CreateSeatRequest req) {
    screens.findById(req.screenId()).orElseThrow(() -> new NotFoundException("Screen not found"));
    var seat = new Seat(UUID.randomUUID(), req.screenId(), req.rowLabel(), req.seatNumber(), req.seatType(), true, Instant.now());
    seats.save(seat);
    return new SeatDto(seat.getId(), seat.getScreenId(), seat.getRowLabel(), seat.getSeatNumber(), seat.getSeatType(), seat.isActive());
  }

  @PutMapping("/seats/{seatId}/active") @PreAuthorize("hasRole('PARTNER')")
  public SeatDto updateSeatActive(@PathVariable UUID seatId, @RequestParam boolean active) {
    var seat = seats.findById(seatId).orElseThrow(() -> new NotFoundException("Seat not found"));
    seat.setActive(active); seats.save(seat);
    return new SeatDto(seat.getId(), seat.getScreenId(), seat.getRowLabel(), seat.getSeatNumber(), seat.getSeatType(), seat.isActive());
  }
}
