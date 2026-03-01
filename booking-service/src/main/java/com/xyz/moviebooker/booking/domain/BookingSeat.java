package com.xyz.moviebooker.booking.domain;

import jakarta.persistence.*; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="booking_seats", schema="booking")
public class BookingSeat {
  @Id private UUID id;
  @Column(name="booking_id",nullable=false) private UUID bookingId;
  @Column(name="show_id",nullable=false) private UUID showId;
  @Column(name="seat_id",nullable=false) private UUID seatId;
  @Column(name="created_at",nullable=false) private Instant createdAt;
  protected BookingSeat(){}
  public BookingSeat(UUID id,UUID bookingId,UUID showId,UUID seatId,Instant createdAt){this.id=id;this.bookingId=bookingId;this.showId=showId;this.seatId=seatId;this.createdAt=createdAt;}
  public UUID getSeatId(){return seatId;}
}
