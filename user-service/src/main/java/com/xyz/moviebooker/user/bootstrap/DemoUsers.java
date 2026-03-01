package com.xyz.moviebooker.user.bootstrap;

import com.xyz.moviebooker.user.domain.User; import com.xyz.moviebooker.user.repo.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.time.Instant;

@Configuration
public class DemoUsers {
  @Bean CommandLineRunner seed(@Value("${app.bootstrapDemo:false}") boolean enabled, UserRepository repo) {
    return args -> {
      if(!enabled) return;
      if(repo.count()>0) return;
      repo.save(new User("user-123","user123@demo.com","+91-9999999999", Instant.now()));
    };
  }
}
