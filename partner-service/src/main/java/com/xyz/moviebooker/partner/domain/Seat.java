package com.xyz.moviebooker.partner.domain;

import jakarta.persistence.*; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="seats", schema="partner")
public class Seat {
  @Id private UUID id;
  @Column(name="screen_id",nullable=false) private UUID screenId;
  @Column(name="row_label",nullable=false,length=10) private String rowLabel;
  @Column(name="seat_number",nullable=false) private int seatNumber;
  @Column(name="seat_type",nullable=false,length=30) private String seatType;
  @Column(nullable=false) private boolean active;
  @Column(nullable=false,name="created_at") private Instant createdAt;
  protected Seat(){}
  public Seat(UUID id,UUID screenId,String rowLabel,int seatNumber,String seatType,boolean active,Instant createdAt){this.id=id;this.screenId=screenId;this.rowLabel=rowLabel;this.seatNumber=seatNumber;this.seatType=seatType;this.active=active;this.createdAt=createdAt;}
  public UUID getId(){return id;} public UUID getScreenId(){return screenId;} public String getRowLabel(){return rowLabel;} public int getSeatNumber(){return seatNumber;}
  public String getSeatType(){return seatType;} public boolean isActive(){return active;} public void setActive(boolean a){this.active=a;}
}
