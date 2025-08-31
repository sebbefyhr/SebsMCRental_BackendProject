drop table if exists mcbooking, motorcycle, authorities, users, customer, address;

create table address
(
    id      int primary key auto_increment not null,
    street  varchar(45) not null,
    zipcode varchar(10) not null,
    city    varchar(45) not null
);

create table customer
(
    id         int primary key auto_increment not null,
    first_name varchar(30) not null,
    last_name  varchar(45) not null,
    email      varchar(45) not null unique,
    address    int         not null,
    enabled    boolean     not null,
    foreign key (address) references address (id)
);

create table users
(
    username varchar(45) not null primary key,
    password varchar(68) not null,
    enabled  boolean     not null
);


create table authorities
(
    username varchar(45) not null primary key,
    authority varchar(45) not null,
    constraint authorities_idx_1 unique (username, authority),
    constraint authorities_ibfk_1
    foreign key (username)
    references users (username)
);


create table motorcycle
(
    id                   int primary key auto_increment not null,
    brand                varchar(50) not null,
    model                varchar(50) not null,
    price_per_day_in_sek bigint      not null,
    is_rented            boolean     not null
);

create table mcbooking
(
    id                 int primary key auto_increment not null,
    start_time         date   not null,
    end_time           date   not null,
    total_price_in_sek double not null,
    total_price_in_GBP double default 0.0,
    customer           int    not null,
    mc                 int    not null,
    foreign key (customer) references customer (id),
    foreign key (mc) references motorcycle (id)
);
