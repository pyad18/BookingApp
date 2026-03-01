package com.xyz.moviebooker.partner.api;

import com.xyz.moviebooker.shared.SeatDto;
import com.xyz.moviebooker.shared.TheatreDto;
import com.xyz.moviebooker.partner.common.errors.NotFoundException;
import com.xyz.moviebooker.partner.repo.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController @RequestMapping("/api/internal") @Tag(name="Partner (Internal)")
public class PartnerInternalController {
  private final TheatreRepository theatres; private final ScreenRepository screens; private final SeatRepository seats;
  public PartnerInternalController(TheatreRepository theatres, ScreenRepository screens, SeatRepository seats) {
    this.theatres=theatres; this.screens=screens; this.seats=seats;
  }

  @GetMapping("/screens/{screenId}")
  @PreAuthorize("hasRole('INTERNAL') or hasRole('USER') or hasRole('PARTNER')")
  public TheatreDto screenMeta(@PathVariable UUID screenId) {
    var screen = screens.findById(screenId).orElseThrow(() -> new NotFoundException("Screen not found"));
    var theatre = theatres.findById(screen.getTheatreId()).orElseThrow(() -> new NotFoundException("Theatre not found"));
    return new TheatreDto(theatre.getId(), theatre.getName(), theatre.getCity(), theatre.getAddress(), screen.getId(), screen.getName());
  }

  @GetMapping("/screens/{screenId}/seats")
  @PreAuthorize("hasRole('INTERNAL') or hasRole('USER') or hasRole('PARTNER')")
  public List<SeatDto> seats(@PathVariable UUID screenId, @RequestParam(defaultValue="true") boolean onlyActive) {
    var list = onlyActive ? seats.findByScreenIdAndActiveTrue(screenId) : seats.findByScreenId(screenId);
    return list.stream().map(s -> new SeatDto(s.getId(), s.getScreenId(), s.getRowLabel(), s.getSeatNumber(), s.getSeatType(), s.isActive()))
        .collect(Collectors.toList());
  }
}
