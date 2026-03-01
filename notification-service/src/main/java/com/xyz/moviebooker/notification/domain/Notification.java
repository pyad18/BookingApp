package com.xyz.moviebooker.notification.domain;

import jakarta.persistence.*; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="notifications", schema="notification")
public class Notification {
  @Id private UUID id;
  @Column(name="user_id",nullable=false,length=120) private String userId;
  @Column(nullable=false,length=20) private String channel;
  @Column(length=200) private String subject;
  @Column(nullable=false,columnDefinition="text") private String body;
  @Column(name="correlation_id",length=120) private String correlationId;
  @Column(name="created_at",nullable=false) private Instant createdAt;
  protected Notification(){}
  public Notification(UUID id,String userId,String channel,String subject,String body,String correlationId,Instant createdAt){
    this.id=id;this.userId=userId;this.channel=channel;this.subject=subject;this.body=body;this.correlationId=correlationId;this.createdAt=createdAt;
  }
}
