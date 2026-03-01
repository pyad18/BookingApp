package com.xyz.moviebooker.catalog.api;

import com.xyz.moviebooker.shared.ShowDto;
import com.xyz.moviebooker.catalog.common.errors.NotFoundException;
import com.xyz.moviebooker.catalog.repo.ShowRepository;
import com.xyz.moviebooker.catalog.repo.ShowSeatRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController @RequestMapping("/api/internal") @Tag(name="Catalog (Internal)")
public class CatalogInternalController {
  private final ShowRepository shows; private final ShowSeatRepository showSeats;
  public CatalogInternalController(ShowRepository shows, ShowSeatRepository showSeats){this.shows=shows;this.showSeats=showSeats;}

  @GetMapping("/shows/{showId}") @PreAuthorize("hasRole('INTERNAL')")
  public ShowDto show(@PathVariable UUID showId) {
    var s = shows.findById(showId).orElseThrow(() -> new NotFoundException("Show not found"));
    return new ShowDto(s.getId(), s.getScreenId(), s.getMovieId(), s.getStartTime(), s.getBasePrice(), s.getStatus());
  }

  @GetMapping("/shows/{showId}/blocked-seats") @PreAuthorize("hasRole('INTERNAL')")
  public List<UUID> blocked(@PathVariable UUID showId) {
    return showSeats.findByShowId(showId).stream()
      .filter(ss -> "BLOCKED".equals(ss.getSeatStatus()))
      .map(ss -> ss.getSeatId())
      .collect(Collectors.toList());
  }
}
