package com.xyz.moviebooker.payment.api;

import com.xyz.moviebooker.shared.PaymentChargeRequest;
import com.xyz.moviebooker.shared.PaymentChargeResponse;
import com.xyz.moviebooker.payment.domain.PaymentTx;
import com.xyz.moviebooker.payment.repo.PaymentTxRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.UUID;

@RestController @RequestMapping("/api") @Tag(name="Payment Service")
public class PaymentController {
  private final PaymentTxRepository repo;
  public PaymentController(PaymentTxRepository repo){this.repo=repo;}

  @PostMapping("/internal/charge") @PreAuthorize("hasRole('INTERNAL')")
  public PaymentChargeResponse charge(@Valid @RequestBody PaymentChargeRequest req) {
    var existing = repo.findByIdempotencyKey(req.idempotencyKey());
    if(existing.isPresent()) {
      var tx = existing.get();
      return new PaymentChargeResponse("SUCCESS".equals(tx.getStatus()), tx.getPaymentRef(), "Idempotent replay");
    }
    // Demo: always succeed
    String paymentRef = "PAY-" + UUID.randomUUID();
    repo.save(new PaymentTx(UUID.randomUUID(), req.userId(), req.amount(), req.currency(), req.method(), req.idempotencyKey(), "SUCCESS", paymentRef, Instant.now()));
    return new PaymentChargeResponse(true, paymentRef, null);
  }
}
