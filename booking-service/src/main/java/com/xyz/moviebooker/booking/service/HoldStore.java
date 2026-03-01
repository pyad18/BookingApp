package com.xyz.moviebooker.booking.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xyz.moviebooker.booking.domain.SeatHold;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

@Component
public class HoldStore {
  private final StringRedisTemplate redis;
  private final ObjectMapper mapper;
  private final Duration ttl;

  public HoldStore(StringRedisTemplate redis, ObjectMapper mapper, @Value("${app.holds.ttlSeconds:600}") long ttlSeconds) {
    this.redis=redis; this.mapper=mapper; this.ttl=Duration.ofSeconds(ttlSeconds);
  }

  private String key(UUID holdId) { return "hold:" + holdId; }

  public void put(SeatHold hold) {
    try {
      redis.opsForValue().set(key(hold.holdId()), mapper.writeValueAsString(hold), ttl);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  public Optional<SeatHold> get(UUID holdId) {
    var json = redis.opsForValue().get(key(holdId));
    if (json == null) return Optional.empty();
    try {
      return Optional.of(mapper.readValue(json, SeatHold.class));
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  public void delete(UUID holdId) {
    redis.delete(key(holdId));
  }
}
