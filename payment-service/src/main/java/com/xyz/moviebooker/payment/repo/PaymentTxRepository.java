package com.xyz.moviebooker.payment.repo;

import com.xyz.moviebooker.payment.domain.PaymentTx; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*; public interface PaymentTxRepository extends JpaRepository<PaymentTx,UUID>{ Optional<PaymentTx> findByIdempotencyKey(String key); }
