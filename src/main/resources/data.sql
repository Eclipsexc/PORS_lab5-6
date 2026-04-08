-- Clients
INSERT INTO clients (id, email, first_name, last_name, phone_number) VALUES
(1, 'ivan.petrenko@gmail.com', 'Ivan', 'Petrenko', '+380501234567'),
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

-- Warehouses
INSERT INTO warehouses (id, city) VALUES
(1, 'LVIV'),
(2, 'LVIV'),
(3, 'LUTSK'),
(4, 'KYIV'),
(5, 'KYIV'),
(6, 'KHARKIV'),
(7, 'DNIPRO'),
(8, 'ODESA'),
(9, 'ODESA'),
(10, 'ZAPORIZHIA'),
(11, 'POLTAVA');

-- Warehouse capacity
INSERT INTO warehouse_capacity (warehouse_id, shipment_type, capacity) VALUES
(1, 'LIGHT', 100), (1, 'SMALL', 50), (1, 'MEDIUM', 30),
(2, 'SMALL', 80), (2, 'MEDIUM', 40), (2, 'LARGE', 20),
(3, 'SMALL', 40), (3, 'MEDIUM', 20), (3, 'LARGE', 10),
(4, 'LIGHT', 200), (4, 'SMALL', 100), (4, 'MEDIUM', 50), (4, 'LARGE', 20), (4, 'PALLET', 15),
(5, 'LIGHT', 150), (5, 'SMALL', 80), (5, 'MEDIUM', 60), (5, 'LARGE', 25),
(6, 'SMALL', 80), (6, 'MEDIUM', 40), (6, 'LARGE', 15), (6, 'PALLET', 10),
(7, 'MEDIUM', 60), (7, 'LARGE', 25), (7, 'PALLET', 12),
(8, 'LIGHT', 150), (8, 'SMALL', 70), (8, 'LARGE', 30), (8, 'PALLET', 20),
(9, 'LIGHT', 120), (9, 'SMALL', 60), (9, 'MEDIUM', 35), (9, 'LARGE', 15),
(10, 'SMALL', 60), (10, 'MEDIUM', 35), (10, 'LARGE', 18),
(11, 'LIGHT', 80), (11, 'SMALL', 45), (11, 'MEDIUM', 25), (11, 'LARGE', 12);

-- Transports
INSERT INTO transports (registration_number, current_warehouse_id) VALUES
('AA1234BB', 1),
('BC5678KM', 4),
('KA9012NO', 6),
('OR3456TU', 8),
('HM7890FX', 7),
('AI2468BD', 2),
('CE1357KN', 5),
('PP8642MR', 9),
('TX9753WQ', 10),
('LK5319HV', 11);

-- Transport load capacity
INSERT INTO transport_load_capacity (registration_number, shipment_type, capacity) VALUES
('AA1234BB', 'LIGHT', 10), ('AA1234BB', 'SMALL', 5),
('BC5678KM', 'SMALL', 15), ('BC5678KM', 'MEDIUM', 3),
('KA9012NO', 'MEDIUM', 10), ('KA9012NO', 'LARGE', 2),
('OR3456TU', 'SMALL', 10), ('OR3456TU', 'MEDIUM', 20), ('OR3456TU', 'LARGE', 5),
('HM7890FX', 'MEDIUM', 20), ('HM7890FX', 'LARGE', 5), ('HM7890FX', 'PALLET', 10),
('AI2468BD', 'LIGHT', 15), ('AI2468BD', 'SMALL', 8), ('AI2468BD', 'MEDIUM', 4),
('CE1357KN', 'SMALL', 12), ('CE1357KN', 'MEDIUM', 8), ('CE1357KN', 'LARGE', 3),
('PP8642MR', 'LIGHT', 20), ('PP8642MR', 'SMALL', 10),
('TX9753WQ', 'MEDIUM', 15), ('TX9753WQ', 'LARGE', 6), ('TX9753WQ', 'PALLET', 3),
('LK5319HV', 'LIGHT', 12), ('LK5319HV', 'SMALL', 6), ('LK5319HV', 'MEDIUM', 3);

-- Routes
INSERT INTO routes (id) VALUES
(1), (2), (3), (4), (5), (6), (7), (8);

-- Route stops
INSERT INTO route_stops (id, stop_order, warehouse_id, route_id) VALUES
(1, 1, 1, 1), (2, 2, 4, 1), (3, 3, 6, 1),
(4, 1, 8, 2), (5, 2, 7, 2), (6, 3, 10, 2),
(7, 1, 4, 3), (8, 2, 11, 3), (9, 3, 6, 3),
(10, 1, 1, 4), (11, 2, 3, 4),
(12, 1, 8, 5), (13, 2, 4, 5),
(14, 1, 6, 6), (15, 2, 7, 6), (16, 3, 8, 6),
(17, 1, 1, 7), (18, 2, 5, 7),
(19, 1, 11, 8), (20, 2, 10, 8);

-- Roads (city connections)
INSERT INTO roads (id, city_from, city_to, distance_in_kilometers) VALUES
(1, 'LVIV', 'LUTSK', 152),
(2, 'LUTSK', 'LVIV', 152),
(3, 'LVIV', 'ZHYTOMYR', 275),
(4, 'ZHYTOMYR', 'LVIV', 275),
(5, 'LUTSK', 'ZHYTOMYR', 186),
(6, 'ZHYTOMYR', 'LUTSK', 186),
(7, 'ZHYTOMYR', 'KYIV', 140),
(8, 'KYIV', 'ZHYTOMYR', 140),
(9, 'KYIV', 'CHERKASY', 192),
(10, 'CHERKASY', 'KYIV', 192),
(11, 'KYIV', 'POLTAVA', 343),
(12, 'POLTAVA', 'KYIV', 343),
(13, 'POLTAVA', 'KHARKIV', 143),
(14, 'KHARKIV', 'POLTAVA', 143),
(15, 'KHARKIV', 'DNIPRO', 218),
(16, 'DNIPRO', 'KHARKIV', 218),
(17, 'DNIPRO', 'ZAPORIZHIA', 85),
(18, 'ZAPORIZHIA', 'DNIPRO', 85),
(19, 'CHERKASY', 'KIROVOGRAD', 130),
(20, 'KIROVOGRAD', 'CHERKASY', 130),
(21, 'KIROVOGRAD', 'DNIPRO', 245),
(22, 'DNIPRO', 'KIROVOGRAD', 245),
(23, 'KIROVOGRAD', 'MYKOLAIV', 185),
(24, 'MYKOLAIV', 'KIROVOGRAD', 185),
(25, 'MYKOLAIV', 'ODESA', 132),
(26, 'ODESA', 'MYKOLAIV', 132),
(27, 'LVIV', 'CHERNIVTSI', 275),
(28, 'CHERNIVTSI', 'LVIV', 275),
(29, 'CHERNIVTSI', 'UMAN', 345),
(30, 'UMAN', 'CHERNIVTSI', 345),
(31, 'UMAN', 'ODESA', 270),
(32, 'ODESA', 'UMAN', 270),
(33, 'UMAN', 'CHERKASY', 165),
(34, 'CHERKASY', 'UMAN', 165),
(35, 'ZAPORIZHIA', 'KRYVYI_RIH', 170),
(36, 'KRYVYI_RIH', 'ZAPORIZHIA', 170),
(37, 'KRYVYI_RIH', 'MYKOLAIV', 160),
(38, 'MYKOLAIV', 'KRYVYI_RIH', 160),
(39, 'KYIV', 'SUMY', 350),
(40, 'SUMY', 'KYIV', 350),
(41, 'SUMY', 'KHARKIV', 183),
(42, 'KHARKIV', 'SUMY', 183);

-- Shipments (using fixed UUIDs for reproducibility)

-- CLOSED shipments
INSERT INTO shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status, current_warehouse_id, current_transport_id, next_warehouse_id, sent_at) VALUES
('11111111-1111-1111-1111-111111111111', 1, 2, 1, 'SMALL', 'CLOSED', NULL, NULL, NULL, CURRENT_TIMESTAMP),
('22222222-2222-2222-2222-222222222222', 3, 4, 2, 'MEDIUM', 'CLOSED', NULL, NULL, NULL, CURRENT_TIMESTAMP),
('33333333-3333-3333-3333-333333333333', 5, 6, 5, 'LIGHT', 'CLOSED', NULL, NULL, NULL, CURRENT_TIMESTAMP),
('44444444-4444-4444-4444-444444444444', 7, 8, 7, 'LARGE', 'CLOSED', NULL, NULL, NULL, CURRENT_TIMESTAMP);

-- PENDING shipments
INSERT INTO shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status, current_warehouse_id, current_transport_id, next_warehouse_id, sent_at) VALUES
('55555555-5555-5555-5555-555555555555', 2, 3, 1, 'SMALL', 'PENDING', 1, NULL, 4, CURRENT_TIMESTAMP),
('66666666-6666-6666-6666-666666666666', 4, 5, 2, 'LIGHT', 'PENDING', 8, NULL, 7, CURRENT_TIMESTAMP),
('77777777-7777-7777-7777-777777777777', 6, 7, 3, 'MEDIUM', 'PENDING', 4, NULL, 11, CURRENT_TIMESTAMP);

-- READY_FOR_TRANSIT shipments
INSERT INTO shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status, current_warehouse_id, current_transport_id, next_warehouse_id, sent_at) VALUES
('88888888-8888-8888-8888-888888888888', 8, 9, 4, 'SMALL', 'READY_FOR_TRANSIT', 1, NULL, 3, CURRENT_TIMESTAMP),
('99999999-9999-9999-9999-999999999999', 10, 11, 6, 'LARGE', 'READY_FOR_TRANSIT', 6, NULL, 7, CURRENT_TIMESTAMP);

-- IN_TRANSIT shipments
INSERT INTO shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status, current_warehouse_id, current_transport_id, next_warehouse_id, sent_at) VALUES
('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 1, 12, 1, 'LIGHT', 'IN_TRANSIT', NULL, 'AA1234BB', 4, CURRENT_TIMESTAMP),
('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 3, 5, 2, 'MEDIUM', 'IN_TRANSIT', NULL, 'OR3456TU', 7, CURRENT_TIMESTAMP),
('cccccccc-cccc-cccc-cccc-cccccccccccc', 7, 9, 3, 'SMALL', 'IN_TRANSIT', NULL, 'KA9012NO', 11, CURRENT_TIMESTAMP),
('dddddddd-dddd-dddd-dddd-dddddddddddd', 12, 10, 7, 'LIGHT', 'IN_TRANSIT', NULL, 'BC5678KM', 5, CURRENT_TIMESTAMP);

-- DELIVERED shipments
INSERT INTO shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status, current_warehouse_id, current_transport_id, next_warehouse_id, sent_at) VALUES
('eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 11, 1, 8, 'MEDIUM', 'DELIVERED', 10, NULL, NULL, CURRENT_TIMESTAMP),
('ffffffff-ffff-ffff-ffff-ffffffffffff', 9, 2, 5, 'SMALL', 'DELIVERED', 4, NULL, NULL, CURRENT_TIMESTAMP);

-- Update auto-increment sequences after manual insertion
ALTER TABLE clients ALTER COLUMN id RESTART WITH 100;
ALTER TABLE warehouses ALTER COLUMN id RESTART WITH 100;
ALTER TABLE routes ALTER COLUMN id RESTART WITH 100;
ALTER TABLE route_stops ALTER COLUMN id RESTART WITH 100;
ALTER TABLE roads ALTER COLUMN id RESTART WITH 100;
