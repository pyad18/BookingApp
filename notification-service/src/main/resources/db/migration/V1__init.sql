create schema if not exists notification;
create table if not exists notification.notifications(
  id uuid primary key,
  user_id varchar(120) not null,
  channel varchar(20) not null,
  subject varchar(200),
  body text not null,
  correlation_id varchar(120),
  created_at timestamptz not null
);
