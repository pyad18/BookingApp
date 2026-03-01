create schema if not exists booking;

create table if not exists booking.bookings(
  id uuid primary key,
  user_id varchar(120) not null,
  show_id uuid not null,
  screen_id uuid not null,
  status varchar(20) not null,
  currency varchar(10) not null,
  base_amount numeric(12,2) not null,
  discount_amount numeric(12,2) not null,
  final_amount numeric(12,2) not null,
  payment_ref varchar(120),
  created_at timestamptz not null
);

create table if not exists booking.booking_seats(
  id uuid primary key,
  booking_id uuid not null references booking.bookings(id) on delete cascade,
  show_id uuid not null,
  seat_id uuid not null,
  created_at timestamptz not null,
  unique(show_id, seat_id)
);
