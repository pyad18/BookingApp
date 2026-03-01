package com.xyz.moviebooker.catalog.bootstrap;

import com.xyz.moviebooker.catalog.domain.Movie;
import com.xyz.moviebooker.catalog.repo.MovieRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.time.Instant;
import java.util.UUID;

@Configuration
public class DemoCatalog {
  @Bean CommandLineRunner seed(@Value("${app.bootstrapDemo:false}") boolean enabled, MovieRepository movies) {
    return args -> {
      if(!enabled) return;
      if(movies.count()>0) return;
      movies.save(new Movie(UUID.randomUUID(),"Inception","EN",148, Instant.now()));
      movies.save(new Movie(UUID.randomUUID(),"3 Idiots","HI",170, Instant.now()));
    };
  }
}
