package com.xyz.moviebooker.user.domain;

import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="users", schema="users")
public class User {
  @Id @Column(name="user_id", length=120) private String userId;
  @Column(nullable=false,length=200) private String email;
  @Column(length=30) private String phone;
  @Column(nullable=false,name="created_at") private Instant createdAt;
  protected User(){}
  public User(String userId,String email,String phone,Instant createdAt){this.userId=userId;this.email=email;this.phone=phone;this.createdAt=createdAt;}
  public String getUserId(){return userId;} public String getEmail(){return email;} public String getPhone(){return phone;}
}
