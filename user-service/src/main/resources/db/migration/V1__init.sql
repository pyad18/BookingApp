create schema if not exists users;
create table if not exists users.users(
  user_id varchar(120) primary key,
  email varchar(200) not null,
  phone varchar(30),
  created_at timestamptz not null
);
