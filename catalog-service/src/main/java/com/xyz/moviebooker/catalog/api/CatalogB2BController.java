package com.xyz.moviebooker.catalog.api;

import com.xyz.moviebooker.shared.ShowDto;
import com.xyz.moviebooker.catalog.api.dto.*;
import com.xyz.moviebooker.catalog.common.errors.NotFoundException;
import com.xyz.moviebooker.catalog.domain.Show;
import com.xyz.moviebooker.catalog.domain.ShowSeat;
import com.xyz.moviebooker.catalog.repo.ShowRepository;
import com.xyz.moviebooker.catalog.repo.ShowSeatRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;

@RestController @RequestMapping("/api/b2b") @Tag(name="Catalog (B2B)")
public class CatalogB2BController {
  private final ShowRepository shows; private final ShowSeatRepository showSeats;
  public CatalogB2BController(ShowRepository shows, ShowSeatRepository showSeats){this.shows=shows;this.showSeats=showSeats;}

  @PostMapping("/shows") @PreAuthorize("hasRole('PARTNER')")
  public ShowDto createShow(@Valid @RequestBody CreateShowRequest req) {
    var s = new Show(UUID.randomUUID(), req.screenId(), req.movieId(), req.startTime(), req.basePrice(), "ACTIVE", Instant.now());
    shows.save(s);
    return new ShowDto(s.getId(), s.getScreenId(), s.getMovieId(), s.getStartTime(), s.getBasePrice(), s.getStatus());
  }

  @PutMapping("/shows/{showId}") @PreAuthorize("hasRole('PARTNER')")
  public ShowDto updateShow(@PathVariable UUID showId, @Valid @RequestBody UpdateShowRequest req) {
    var s = shows.findById(showId).orElseThrow(() -> new NotFoundException("Show not found"));
    s.setStartTime(req.startTime()); s.setBasePrice(req.basePrice()); s.setStatus(req.status());
    shows.save(s);
    return new ShowDto(s.getId(), s.getScreenId(), s.getMovieId(), s.getStartTime(), s.getBasePrice(), s.getStatus());
  }

  @DeleteMapping("/shows/{showId}") @PreAuthorize("hasRole('PARTNER')")
  public void deleteShow(@PathVariable UUID showId) {
    shows.deleteById(showId);
  }

  // Seat inventory allocation: create rows in show_seats, mark blocked vs available
  @PostMapping("/shows/{showId}/inventory") @PreAuthorize("hasRole('PARTNER')")
  public void allocateInventory(@PathVariable UUID showId, @Valid @RequestBody InventoryRequest req) {
    shows.findById(showId).orElseThrow(() -> new NotFoundException("Show not found"));
    // Update existing show_seats only; creation for seats is handled lazily by booking-service if missing.
    var existing = showSeats.findByShowId(showId);
    for (var ss : existing) {
      boolean blocked = req.blockedSeatIds().contains(ss.getSeatId());
      ss.setSeatStatus(blocked ? "BLOCKED":"AVAILABLE");
      ss.setUpdatedAt(Instant.now());
    }
    showSeats.saveAll(existing);
  }
}
