create schema if not exists partner;
create table if not exists partner.theatres(
  id uuid primary key,
  name varchar(200) not null,
  city varchar(120) not null,
  address varchar(400) not null,
  created_at timestamptz not null
);
create table if not exists partner.screens(
  id uuid primary key,
  theatre_id uuid not null references partner.theatres(id) on delete cascade,
  name varchar(120) not null,
  created_at timestamptz not null
);
create table if not exists partner.seats(
  id uuid primary key,
  screen_id uuid not null references partner.screens(id) on delete cascade,
  row_label varchar(10) not null,
  seat_number int not null,
  seat_type varchar(30) not null,
  active boolean not null default true,
  created_at timestamptz not null,
  unique(screen_id,row_label,seat_number)
);
