package com.xyz.moviebooker.catalog.domain;

import jakarta.persistence.*; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="show_seats", schema="catalog")
public class ShowSeat {
  @Id private UUID id;
  @Column(name="show_id",nullable=false) private UUID showId;
  @Column(name="seat_id",nullable=false) private UUID seatId;
  @Column(name="seat_status",nullable=false,length=20) private String seatStatus;
  @Column(name="updated_at",nullable=false) private Instant updatedAt;
  protected ShowSeat(){}
  public ShowSeat(UUID id,UUID showId,UUID seatId,String seatStatus,Instant updatedAt){this.id=id;this.showId=showId;this.seatId=seatId;this.seatStatus=seatStatus;this.updatedAt=updatedAt;}
  public UUID getSeatId(){return seatId;} public String getSeatStatus(){return seatStatus;}
  public void setSeatStatus(String s){this.seatStatus=s;} public void setUpdatedAt(Instant t){this.updatedAt=t;}
}
