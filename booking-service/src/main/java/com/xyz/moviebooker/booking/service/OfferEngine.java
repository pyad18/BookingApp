package com.xyz.moviebooker.booking.service;

import com.xyz.moviebooker.shared.ShowDto;
import com.xyz.moviebooker.shared.TheatreDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.ZoneOffset;
import java.util.List;

@Component
public class OfferEngine {

  private final boolean thirdEnabled;
  private final List<String> thirdCities;
  private final List<String> thirdTheatres;

  private final boolean afternoonEnabled;
  private final int afternoonDiscount;
  private final int startHour;
  private final int endHour;

  public OfferEngine(
      @Value("${app.offers.thirdTicketHalfOff.enabled:true}") boolean thirdEnabled,
      @Value("${app.offers.thirdTicketHalfOff.eligibleCities}") List<String> thirdCities,
      @Value("${app.offers.thirdTicketHalfOff.eligibleTheatreNames}") List<String> thirdTheatres,
      @Value("${app.offers.afternoonShow.enabled:true}") boolean afternoonEnabled,
      @Value("${app.offers.afternoonShow.discountPercent:20}") int afternoonDiscount,
      @Value("${app.offers.afternoonShow.startHourInclusive:12}") int startHour,
      @Value("${app.offers.afternoonShow.endHourExclusive:18}") int endHour
  ) {
    this.thirdEnabled=thirdEnabled; this.thirdCities=thirdCities; this.thirdTheatres=thirdTheatres;
    this.afternoonEnabled=afternoonEnabled; this.afternoonDiscount=afternoonDiscount; this.startHour=startHour; this.endHour=endHour;
  }

  public record PriceResult(BigDecimal baseAmount, BigDecimal discount, BigDecimal finalAmount) {}

  public PriceResult price(TheatreDto theatre, ShowDto show, int ticketCount) {
    BigDecimal base = show.basePrice().multiply(BigDecimal.valueOf(ticketCount));
    BigDecimal discount = BigDecimal.ZERO;

    if (thirdEnabled && ticketCount >= 3 &&
        containsIgnoreCase(thirdCities, theatre.city()) &&
        containsIgnoreCase(thirdTheatres, theatre.theatreName())) {
      discount = discount.add(show.basePrice().multiply(BigDecimal.valueOf(0.5))); // half off one ticket
    }

    if (afternoonEnabled) {
      int hour = show.startTime().atOffset(ZoneOffset.UTC).getHour();
      if (hour >= startHour && hour < endHour) {
        discount = discount.add(base.multiply(BigDecimal.valueOf(afternoonDiscount)).divide(BigDecimal.valueOf(100)));
      }
    }

    BigDecimal finalAmount = base.subtract(discount);
    return new PriceResult(base, discount, finalAmount.max(BigDecimal.ZERO));
  }

  private boolean containsIgnoreCase(List<String> list, String s) {
    return list.stream().anyMatch(x -> x.equalsIgnoreCase(s));
  }
}
