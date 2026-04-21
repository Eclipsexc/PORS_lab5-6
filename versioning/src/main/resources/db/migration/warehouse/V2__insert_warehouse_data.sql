INSERT INTO WAREHOUSE_SCHEMA.warehouses (id, city) VALUES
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

INSERT INTO WAREHOUSE_SCHEMA.warehouse_capacity (warehouse_id, shipment_type, capacity) VALUES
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

ALTER TABLE WAREHOUSE_SCHEMA.warehouses ALTER COLUMN id RESTART WITH 100;
