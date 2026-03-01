package com.xyz.moviebooker.partner.domain;

import jakarta.persistence.*; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="screens", schema="partner")
public class Screen {
  @Id private UUID id;
  @Column(name="theatre_id",nullable=false) private UUID theatreId;
  @Column(nullable=false,length=120) private String name;
  @Column(nullable=false,name="created_at") private Instant createdAt;
  protected Screen(){}
  public Screen(UUID id,UUID theatreId,String name,Instant createdAt){this.id=id;this.theatreId=theatreId;this.name=name;this.createdAt=createdAt;}
  public UUID getId(){return id;} public UUID getTheatreId(){return theatreId;} public String getName(){return name;}
}
