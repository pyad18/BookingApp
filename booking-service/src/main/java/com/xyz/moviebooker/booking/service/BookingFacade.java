package com.xyz.moviebooker.booking.service;

import com.xyz.moviebooker.booking.clients.ServiceClients;
import com.xyz.moviebooker.shared.*;
import com.xyz.moviebooker.booking.api.dto.*;
import com.xyz.moviebooker.booking.common.errors.*;
import com.xyz.moviebooker.booking.domain.*;
import com.xyz.moviebooker.booking.repo.*;
import com.xyz.moviebooker.booking.messaging.BookingEventPublisher;
import com.xyz.moviebooker.shared.events.BookingConfirmedEvent;
import com.xyz.moviebooker.shared.events.BookingCancelledEvent;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;

@Service
public class BookingFacade {
  private final HoldStore holds;
  private final ServiceClients clients;
  private final OfferEngine offers;
  private final BookingRepository bookingRepo;
  private final BookingSeatRepository seatRepo;
  private final BookingEventPublisher events;

  public BookingFacade(HoldStore holds, ServiceClients clients, OfferEngine offers, BookingRepository bookingRepo, BookingSeatRepository seatRepo, BookingEventPublisher events) {
    this.holds=holds; this.clients=clients; this.offers=offers; this.bookingRepo=bookingRepo; this.seatRepo=seatRepo; this.events=events;
  }

  public CreateHoldResponse createHold(String userId, CreateHoldRequest req) {
    // validate seats are active
    var activeSeats = clients.seats(req.screenId()).stream().map(SeatDto::id).collect(java.util.stream.Collectors.toSet());
    for (var seatId : req.seatIds()) {
      if (!activeSeats.contains(seatId)) throw new BadRequestException("Seat not active/does not exist: " + seatId);
    }
    // validate show exists and belongs to screen
    ShowDto show = clients.show(req.showId());
    if (!show.screenId().equals(req.screenId())) throw new BadRequestException("showId does not match screenId");
    // validate seat inventory not blocked
    var blocked = new HashSet<>(clients.blockedSeats(req.showId()));
    for (var seatId : req.seatIds()) {
      if (blocked.contains(seatId)) throw new ConflictException("Seat blocked by theatre inventory: " + seatId);
    }
    var hold = new SeatHold(UUID.randomUUID(), userId, req.showId(), req.screenId(), req.seatIds(), Instant.now());
    holds.put(hold);
    return new CreateHoldResponse(hold.holdId());
  }

  @Transactional
  public BookingResponse confirm(String userId, ConfirmBookingRequest req) {
    var hold = holds.get(req.holdId()).orElseThrow(() -> new NotFoundException("Hold expired/not found"));
    if (!hold.userId().equals(userId)) throw new BadRequestException("Hold does not belong to user");
    ShowDto show = clients.show(hold.showId());
    TheatreDto theatre = clients.screenMeta(hold.screenId());

    var price = offers.price(theatre, show, hold.seatIds().size());
    // payment
    String idemKey = "BOOKING-" + hold.holdId();
    var payResp = clients.charge(new PaymentChargeRequest(userId, price.finalAmount(), "INR", req.paymentMethod(), idemKey));
    if (!payResp.success()) throw new ConflictException("Payment failed: " + payResp.failureReason());

    // lock seats in DB (unique(show_id, seat_id) prevents double booking)
    UUID bookingId = UUID.randomUUID();
    var booking = new Booking(bookingId, userId, hold.showId(), hold.screenId(), "CONFIRMED", "INR", price.baseAmount(), price.discount(), price.finalAmount(), payResp.paymentRef(), Instant.now());
    bookingRepo.save(booking);
    try {
      for (var seatId : hold.seatIds()) {
        seatRepo.save(new BookingSeat(UUID.randomUUID(), bookingId, hold.showId(), seatId, Instant.now()));
      }
    } catch (Exception e) {
      // likely unique constraint violation -> seat already booked
      throw new ConflictException("One or more seats already booked. Please choose different seats.");
    } finally {
      holds.delete(hold.holdId());
    }

    // async notification via Kafka event (notification-service consumes)
    events.publishBookingConfirmed(new BookingConfirmedEvent(
        bookingId, userId, hold.showId(), hold.screenId(), hold.seatIds(),
        "INR", price.baseAmount(), price.discount(), price.finalAmount(),
        payResp.paymentRef(), Instant.now()
    ));

    return new BookingResponse(bookingId, hold.showId(), hold.seatIds(), price.baseAmount(), price.discount(), price.finalAmount(), payResp.paymentRef(), "CONFIRMED");
  }

  @Transactional
  public Map<UUID,String> bulkCancel(String userId, BulkCancelRequest req) {
    Map<UUID,String> out = new LinkedHashMap<>();
    for (var bookingId : req.bookingIds()) {
      try {
        cancelOne(userId, bookingId);
        out.put(bookingId, "CANCELLED");
      } catch (Exception e) {
        out.put(bookingId, "FAILED: " + e.getMessage());
      }
    }
    return out;
  }

  private void cancelOne(String userId, UUID bookingId) {
    var b = bookingRepo.findById(bookingId).orElseThrow(() -> new NotFoundException("Booking not found"));
    if (!b.getUserId().equals(userId)) throw new BadRequestException("Booking not owned by user");
    if ("CANCELLED".equals(b.getStatus())) return;
    b.setStatus("CANCELLED");
    bookingRepo.save(b);
    seatRepo.deleteByBookingId(bookingId);
    clients.notify(new NotificationRequest(userId, "EMAIL", "Booking Cancelled", "Booking " + bookingId + " cancelled.", bookingId.toString()));
  }
}
