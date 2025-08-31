insert into address (street, zipcode, city)
values ('6 Mesta Trail', '48315', 'Shanggan'),
       ('4190 Stang Pass', '48135', 'Cimaragas'),
       ('500 Dovetail Street', '8893', 'Springbok'),
       ('10197 Lotheville Alley', '870151', 'Limoges'),
       ('71 Colorado Lane', '523 32', 'Ulricehamn'),
       ('4 Dixon Alley', '18613', 'Tunasbaru'),
       ('76 Buena Vista Parkway', '26300-000', 'Queimados');

insert into customer (first_name, last_name, email, address, enabled)
values ('Sebastian', 'Fyr', 'sebbe.fyr@yaelev.se', 6, true),
       ('Risa', 'Pree', 'rpree0@java.com', 1, true),
       ('Trent', 'Parr', 'tparr1@businessinsider.com', 4, true), /*tass*/
       ('Dotty', 'Daily', 'ddaily2@thetimes.co.uk', 7, true), /*tass*/
       ('Lainey', 'Sherreard', 'lsherreard3@github.io', 2, true), /*tass*/
       ('Loleta', 'Cantle', 'lcantle4@redcross.org', 5, true), /*tass*/
       ('Lorelle', 'Plevey', 'lplevey5@dion.ne.jp', 3, true), /*tass*/
       ('Cherish', 'ctoderini6', 'ctoderini6@123-reg.co.uk', 5, true), /*tass*/
       ('Faye', 'Almeida', 'falmeida7@theatlantic.com', 6, true); /*tass*/

insert into users
values ('sebfyr', '{bcrypt}$2a$10$6bG4TGneH9MNyo6AE5y6R.sm4E7kv/cv.5rfUVJaECQYdZ1G6/5Le', 1),/*tass*/
       ('rpree0', '{bcrypt}$2a$10$GBv0kn5KesIvT3dt.xXiseom4sR751bdAICjrBsbygJ8AScqhG38a', 1),/*tass*/
       ('tparr1', '{bcrypt}$2a$10$sAZm6kE2hvV4.RcoScBDy.M2JYAosjvvibwbmtJq76XE2x9nXIy4y', 1),/*tass*/
       ('ddaily2', '{bcrypt}$2a$10$RHabqc4EBDY1k5RuAXBiruoQGXvcwNDEYv6gWzs9XAjugyLnGCRtC', 1),/*tass*/
       ('lsherreard3', '{bcrypt}$2a$10$HY2jQPszCuhMqHfUlG4/Y.B6FxUTxyjYOrNH16HXcYAeh8ZbaApOi', 1),/*tass*/
       ('lcantle4', '{bcrypt}$2a$10$RlEGBeO.t3TdTg08b7Er6eAkflWX4xuYXdNT6f2fURMlI/tGMQve6', 1),/*tass*/
       ('lplevey5', '{bcrypt}$2a$10$tR239zKSY0Waf/nFsItZ3ep.C8w/lj7Dx2.wVeke0EPwuXc7u8OZi', 1),/*tass*/
       ('Toderini', '{bcrypt}$2a$10$kO6t4i9P/FoX232p3Ro6VeO1LbgTN/yH/jexJT12auSP7bm/1nblW', 1),/*tass*/
       ('falmeida7', '{bcrypt}$2a$10$U60bgi6qL79Q/JRDG1IVLu9nbOC/Gsfbmy.9J18zfl1AP73yCBwgS', 1);/*tass*/

insert into authorities
values ('ddaily2', 'ROLE_USER'),
       ('falmeida7', 'ROLE_USER'),
       ('lcantle4', 'ROLE_USER'),
       ('lplevey5', 'ROLE_USER'),
       ('lsherreard3', 'ROLE_USER'),
       ('rpree0', 'ROLE_ADMIN'),
       ('sebfyr', 'ROLE_ADMIN'),
       ('tparr1', 'ROLE_ADMIN');

insert into motorcycle (brand, model, price_per_day_in_sek, is_rented)
values ('Harley Davidson', 'Sportster 1400', 1200, false),
       ('Kawasaki', 'Ninja', 1200, false),
       ('Yamaha', 'YZF-R7', 1200, false),
       ('Husqvarna', 'Norden 901', 1200, false),
       ('BMW', 'F 900 XR', 1200, false),
       ('Harley Davidson', 'Iron 883', 1200, false);

insert into mcbooking (start_time, end_time, total_price_in_sek, customer, mc)
values ('2023-10-25', '2023-10-29', 4800, 3, 1),
       ('2023-11-19', '2023-11-29', 12000, 7, 3),
       ('2023-11-11', '2023-11-29', 28000, 9, 2),
       ('2023-11-19', '2023-11-25', 9500, 8, 5);
