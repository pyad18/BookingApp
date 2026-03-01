package com.xyz.moviebooker.catalog.api;

import com.xyz.moviebooker.shared.ShowDto;
import com.xyz.moviebooker.shared.TheatreDto;
import com.xyz.moviebooker.catalog.clients.PartnerClient;
import com.xyz.moviebooker.catalog.common.errors.NotFoundException;
import com.xyz.moviebooker.catalog.repo.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController @RequestMapping("/api/b2c") @Tag(name="Catalog (B2C)")
public class CatalogB2CController {
  private final MovieRepository movies; private final ShowRepository shows; private final PartnerClient partner;
  public CatalogB2CController(MovieRepository movies, ShowRepository shows, PartnerClient partner){this.movies=movies;this.shows=shows;this.partner=partner;}

  @GetMapping("/shows") @PreAuthorize("hasRole('USER')")
  public List<ShowDto> shows(@RequestParam String date) {
    var d = LocalDate.parse(date);
    Instant from = d.atStartOfDay(ZoneOffset.UTC).toInstant();
    Instant to = d.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();
    return shows.findByStartTimeBetween(from,to).stream()
      .map(s -> new ShowDto(s.getId(), s.getScreenId(), s.getMovieId(), s.getStartTime(), s.getBasePrice(), s.getStatus()))
      .collect(Collectors.toList());
  }

  @GetMapping("/theatres-running") @PreAuthorize("hasRole('USER')")
  public Map<String, List<Map<String,Object>>> theatresRunning(@RequestParam String city, @RequestParam String date, @RequestParam String movieTitle) {
    var movie = movies.findByTitleIgnoreCase(movieTitle).orElseThrow(() -> new NotFoundException("Movie not found: "+movieTitle));
    var d = LocalDate.parse(date);
    Instant from = d.atStartOfDay(ZoneOffset.UTC).toInstant();
    Instant to = d.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();
    var list = shows.findByMovieIdAndStartTimeBetween(movie.getId(), from, to);
    // enrich theatre meta via partner service, filter by city
    Map<String, List<Map<String,Object>>> out = new LinkedHashMap<>();
    for (var s : list) {
      TheatreDto meta = partner.screenMeta(s.getScreenId());
      if (!meta.city().equalsIgnoreCase(city)) continue;
      String key = meta.theatreName() + " (" + meta.screenName() + ")";
      out.computeIfAbsent(key, k -> new ArrayList<>());
      out.get(key).add(Map.of(
        "showId", s.getId(),
        "screenId", s.getScreenId(),
        "startTime", s.getStartTime(),
        "basePrice", s.getBasePrice(),
        "status", s.getStatus()
      ));
    }
    return out;
  }
}
