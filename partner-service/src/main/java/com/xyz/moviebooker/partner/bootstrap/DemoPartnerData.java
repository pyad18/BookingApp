package com.xyz.moviebooker.partner.bootstrap;

import com.xyz.moviebooker.partner.domain.*; import com.xyz.moviebooker.partner.repo.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.time.Instant;
import java.util.UUID;

@Configuration
public class DemoPartnerData {
  @Bean CommandLineRunner seed(@Value("${app.bootstrapDemo:false}") boolean enabled, TheatreRepository theatres, ScreenRepository screens, SeatRepository seats) {
    return args -> {
      if(!enabled) return;
      if(theatres.count()>0) return;
      var t = new Theatre(UUID.randomUUID(),"PVR Orion","Bangalore","Orion Mall, Rajajinagar", Instant.now());
      theatres.save(t);
      var s = new Screen(UUID.randomUUID(), t.getId(), "Screen 1", Instant.now());
      screens.save(s);
      String[] rows = {"A","B","C","D","E"};
      for (String r : rows) for(int i=1;i<=10;i++) seats.save(new Seat(UUID.randomUUID(), s.getId(), r, i, "REGULAR", true, Instant.now()));
    };
  }
}
