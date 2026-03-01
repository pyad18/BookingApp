create schema if not exists catalog;

create table if not exists catalog.movies(
  id uuid primary key,
  title varchar(200) not null,
  language varchar(50),
  duration_minutes int,
  created_at timestamptz not null,
  unique(title)
);

create table if not exists catalog.shows(
  id uuid primary key,
  screen_id uuid not null,
  movie_id uuid not null references catalog.movies(id),
  start_time timestamptz not null,
  base_price numeric(12,2) not null,
  status varchar(20) not null,
  created_at timestamptz not null
);

create table if not exists catalog.show_seats(
  id uuid primary key,
  show_id uuid not null references catalog.shows(id) on delete cascade,
  seat_id uuid not null,
  seat_status varchar(20) not null, -- AVAILABLE / BLOCKED
  updated_at timestamptz not null,
  unique(show_id, seat_id)
);
