package com.xyz.moviebooker.payment.domain;

import jakarta.persistence.*; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="payment_tx", schema="payment")
public class PaymentTx {
  @Id private UUID id;
  @Column(name="user_id",nullable=false,length=120) private String userId;
  @Column(nullable=false) private java.math.BigDecimal amount;
  @Column(nullable=false,length=10) private String currency;
  @Column(nullable=false,length=30) private String method;
  @Column(name="idempotency_key",nullable=false,length=120) private String idempotencyKey;
  @Column(nullable=false,length=20) private String status;
  @Column(name="payment_ref",length=120) private String paymentRef;
  @Column(name="created_at",nullable=false) private Instant createdAt;
  protected PaymentTx(){}
  public PaymentTx(UUID id,String userId,java.math.BigDecimal amount,String currency,String method,String idempotencyKey,String status,String paymentRef,Instant createdAt){
    this.id=id;this.userId=userId;this.amount=amount;this.currency=currency;this.method=method;this.idempotencyKey=idempotencyKey;this.status=status;this.paymentRef=paymentRef;this.createdAt=createdAt;
  }
  public String getIdempotencyKey(){return idempotencyKey;} public String getStatus(){return status;} public String getPaymentRef(){return paymentRef;}
}
