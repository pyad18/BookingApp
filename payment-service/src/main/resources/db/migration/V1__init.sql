create schema if not exists payment;
create table if not exists payment.payment_tx(
  id uuid primary key,
  user_id varchar(120) not null,
  amount numeric(12,2) not null,
  currency varchar(10) not null,
  method varchar(30) not null,
  idempotency_key varchar(120) not null,
  status varchar(20) not null,
  payment_ref varchar(120),
  created_at timestamptz not null,
  unique(idempotency_key)
);
