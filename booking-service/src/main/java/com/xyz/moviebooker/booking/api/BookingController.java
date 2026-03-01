package com.xyz.moviebooker.booking.api;

import com.xyz.moviebooker.booking.api.dto.*;
import com.xyz.moviebooker.booking.service.BookingFacade;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController @RequestMapping("/api/b2c") @Tag(name="Booking (B2C)")
public class BookingController {
  private final BookingFacade facade;
  public BookingController(BookingFacade facade){this.facade=facade;}

  @PostMapping("/holds") @PreAuthorize("hasRole('USER')")
  public CreateHoldResponse hold(org.springframework.security.core.Authentication auth, @Valid @RequestBody CreateHoldRequest req) {
    return facade.createHold(auth.getName(), req);
  }

  @PostMapping("/bookings:confirm") @PreAuthorize("hasRole('USER')")
  public BookingResponse confirm(org.springframework.security.core.Authentication auth, @Valid @RequestBody ConfirmBookingRequest req) {
    return facade.confirm(auth.getName(), req);
  }

  @PostMapping("/bookings:bulk-cancel") @PreAuthorize("hasRole('USER')")
  public Map<UUID,String> bulkCancel(org.springframework.security.core.Authentication auth, @Valid @RequestBody BulkCancelRequest req) {
    return facade.bulkCancel(auth.getName(), req);
  }
}
