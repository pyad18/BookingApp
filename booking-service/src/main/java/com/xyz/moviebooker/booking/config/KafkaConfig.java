package com.xyz.moviebooker.booking.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration
public class KafkaConfig {
  @Bean
  public String bookingConfirmedTopic(@Value("${topics.bookingConfirmed:booking.confirmed}") String t) {
    return t;
  }

  @Bean
  public String bookingCancelledTopic(@Value("${topics.bookingCancelled:booking.cancelled}") String t) {
    return t;
  }
}
