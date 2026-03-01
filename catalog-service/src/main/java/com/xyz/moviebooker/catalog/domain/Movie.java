package com.xyz.moviebooker.catalog.domain;

import jakarta.persistence.*; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="movies", schema="catalog")
public class Movie {
  @Id private UUID id;
  @Column(nullable=false,length=200) private String title;
  @Column(length=50) private String language;
  @Column(name="duration_minutes") private Integer durationMinutes;
  @Column(name="created_at",nullable=false) private Instant createdAt;
  protected Movie(){}
  public Movie(UUID id,String title,String language,Integer durationMinutes,Instant createdAt){
    this.id=id;this.title=title;this.language=language;this.durationMinutes=durationMinutes;this.createdAt=createdAt;
  }
  public UUID getId(){return id;} public String getTitle(){return title;}
}
