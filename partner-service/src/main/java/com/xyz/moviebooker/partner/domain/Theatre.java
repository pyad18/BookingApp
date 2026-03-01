package com.xyz.moviebooker.partner.domain;

import jakarta.persistence.*; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="theatres", schema="partner")
public class Theatre {
  @Id private UUID id;
  @Column(nullable=false,length=200) private String name;
  @Column(nullable=false,length=120) private String city;
  @Column(nullable=false,length=400) private String address;
  @Column(nullable=false,name="created_at") private Instant createdAt;
  protected Theatre(){}
  public Theatre(UUID id,String name,String city,String address,Instant createdAt){this.id=id;this.name=name;this.city=city;this.address=address;this.createdAt=createdAt;}
  public UUID getId(){return id;} public String getName(){return name;} public String getCity(){return city;} public String getAddress(){return address;}
}
