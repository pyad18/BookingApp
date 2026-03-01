package com.xyz.moviebooker.catalog.domain;

import jakarta.persistence.*; import java.time.*; import java.util.UUID;
@Entity @Table(name="shows", schema="catalog")
public class Show {
  @Id private UUID id;
  @Column(name="screen_id",nullable=false) private UUID screenId;
  @Column(name="movie_id",nullable=false) private UUID movieId;
  @Column(name="start_time",nullable=false) private Instant startTime;
  @Column(name="base_price",nullable=false) private java.math.BigDecimal basePrice;
  @Column(nullable=false,length=20) private String status;
  @Column(name="created_at",nullable=false) private Instant createdAt;
  protected Show(){}
  public Show(UUID id,UUID screenId,UUID movieId,Instant startTime,java.math.BigDecimal basePrice,String status,Instant createdAt){
    this.id=id;this.screenId=screenId;this.movieId=movieId;this.startTime=startTime;this.basePrice=basePrice;this.status=status;this.createdAt=createdAt;
  }
  public UUID getId(){return id;} public UUID getScreenId(){return screenId;} public UUID getMovieId(){return movieId;}
  public Instant getStartTime(){return startTime;} public java.math.BigDecimal getBasePrice(){return basePrice;} public String getStatus(){return status;}
  public void setStartTime(Instant t){this.startTime=t;} public void setBasePrice(java.math.BigDecimal p){this.basePrice=p;} public void setStatus(String s){this.status=s;}
}
