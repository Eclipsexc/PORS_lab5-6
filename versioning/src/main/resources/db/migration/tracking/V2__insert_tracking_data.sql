CREATE SCHEMA IF NOT EXISTS TRACKING_SCHEMA;
SET search_path TO TRACKING_SCHEMA;

INSERT INTO TRACKING_SCHEMA.clients (id, email, first_name, last_name, phone_number)
VALUES (1, 'ivan.petrenko@gmail.com', 'Ivan', 'Petrenko', '+380501234567'),
       (2, 'olena.kovalenko@ukr.net', 'Olena', 'Kovalenko', '+380672345678'),
       (3, 'mykola.savchenko@gmail.com', 'Mykola', 'Savchenko', '+380933456789'),
       (4, 'tetiana.bondarenko@yahoo.com', 'Tetiana', 'Bondarenko', '+380504567890'),
       (5, 'andriy.shevchenko@meta.ua', 'Andriy', 'Shevchenko', '+380675678901'),
       (6, 'natalia.moroz@gmail.com', 'Natalia', 'Moroz', '+380631234567'),
       (7, 'viktor.kravchuk@yahoo.com', 'Viktor', 'Kravchuk', '+380972345678'),
       (8, 'yulia.lysenko@ukr.net', 'Yulia', 'Lysenko', '+380503456789'),
       (9, 'dmytro.tkachenko@gmail.com', 'Dmytro', 'Tkachenko', '+380634567890'),
       (10, 'maryna.polishchuk@meta.ua', 'Maryna', 'Polishchuk', '+380955678901'),
       (11, 'serhiy.rudenko@yahoo.com', 'Serhiy', 'Rudenko', '+380506789012'),
       (12, 'oksana.melnyk@gmail.com', 'Oksana', 'Melnyk', '+380677890123');

INSERT INTO TRACKING_SCHEMA.transports (registration_number, current_warehouse_id)
VALUES ('AA1234BB', 1),
       ('BC5678KM', 4),
       ('KA9012NO', 6),
       ('OR3456TU', 8),
       ('HM7890FX', 7),
       ('AI2468BD', 2),
       ('CE1357KN', 5),
       ('PP8642MR', 9),
       ('TX9753WQ', 10),
       ('LK5319HV', 11);

INSERT INTO TRACKING_SCHEMA.transport_load_capacity (registration_number, shipment_type, capacity)
VALUES ('AA1234BB', 'LIGHT', 10),
       ('AA1234BB', 'SMALL', 5),
       ('BC5678KM', 'SMALL', 15),
       ('BC5678KM', 'MEDIUM', 3),
       ('KA9012NO', 'MEDIUM', 10),
       ('KA9012NO', 'LARGE', 2),
       ('OR3456TU', 'SMALL', 10),
       ('OR3456TU', 'MEDIUM', 20),
       ('OR3456TU', 'LARGE', 5),
       ('HM7890FX', 'MEDIUM', 20),
       ('HM7890FX', 'LARGE', 5),
       ('HM7890FX', 'PALLET', 10),
       ('AI2468BD', 'LIGHT', 15),
       ('AI2468BD', 'SMALL', 8),
       ('AI2468BD', 'MEDIUM', 4),
       ('CE1357KN', 'SMALL', 12),
       ('CE1357KN', 'MEDIUM', 8),
       ('CE1357KN', 'LARGE', 3),
       ('PP8642MR', 'LIGHT', 20),
       ('PP8642MR', 'SMALL', 10),
       ('TX9753WQ', 'MEDIUM', 15),
       ('TX9753WQ', 'LARGE', 6),
       ('TX9753WQ', 'PALLET', 3),
       ('LK5319HV', 'LIGHT', 12),
       ('LK5319HV', 'SMALL', 6),
       ('LK5319HV', 'MEDIUM', 3);

ALTER
SEQUENCE TRACKING_SCHEMA.clients_id_seq RESTART WITH 100;
