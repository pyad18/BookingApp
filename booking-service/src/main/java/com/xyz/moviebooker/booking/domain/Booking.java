package com.xyz.moviebooker.booking.domain;

import jakarta.persistence.*; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="bookings", schema="booking")
public class Booking {
  @Id private UUID id;
  @Column(name="user_id",nullable=false,length=120) private String userId;
  @Column(name="show_id",nullable=false) private UUID showId;
  @Column(name="screen_id",nullable=false) private UUID screenId;
  @Column(nullable=false,length=20) private String status;
  @Column(nullable=false,length=10) private String currency;
  @Column(name="base_amount",nullable=false) private java.math.BigDecimal baseAmount;
  @Column(name="discount_amount",nullable=false) private java.math.BigDecimal discountAmount;
  @Column(name="final_amount",nullable=false) private java.math.BigDecimal finalAmount;
  @Column(name="payment_ref",length=120) private String paymentRef;
  @Column(name="created_at",nullable=false) private Instant createdAt;
  protected Booking(){}
  public Booking(UUID id,String userId,UUID showId,UUID screenId,String status,String currency,java.math.BigDecimal baseAmount,java.math.BigDecimal discountAmount,java.math.BigDecimal finalAmount,String paymentRef,Instant createdAt){
    this.id=id;this.userId=userId;this.showId=showId;this.screenId=screenId;this.status=status;this.currency=currency;this.baseAmount=baseAmount;this.discountAmount=discountAmount;this.finalAmount=finalAmount;this.paymentRef=paymentRef;this.createdAt=createdAt;
  }
  public UUID getId(){return id;} public String getUserId(){return userId;} public UUID getShowId(){return showId;} public String getStatus(){return status;}
  public void setStatus(String s){this.status=s;}
}
