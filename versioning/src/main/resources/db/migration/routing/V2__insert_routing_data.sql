CREATE SCHEMA IF NOT EXISTS ROUTING_SCHEMA;
SET search_path TO ROUTING_SCHEMA;

INSERT INTO ROUTING_SCHEMA.routes (id)
VALUES (1),
       (2),
       (3),
       (4),
       (5),
       (6),
       (7),
       (8);

INSERT INTO ROUTING_SCHEMA.route_stops (id, stop_order, warehouse_id, route_id)
VALUES (1, 1, 1, 1),
       (2, 2, 4, 1),
       (3, 3, 6, 1),
       (4, 1, 8, 2),
       (5, 2, 7, 2),
       (6, 3, 10, 2),
       (7, 1, 4, 3),
       (8, 2, 11, 3),
       (9, 3, 6, 3),
       (10, 1, 1, 4),
       (11, 2, 3, 4),
       (12, 1, 8, 5),
       (13, 2, 4, 5),
       (14, 1, 6, 6),
       (15, 2, 7, 6),
       (16, 3, 8, 6),
       (17, 1, 1, 7),
       (18, 2, 5, 7),
       (19, 1, 11, 8),
       (20, 2, 10, 8);

INSERT INTO ROUTING_SCHEMA.roads (id, city_from, city_to, distance_in_kilometers)
VALUES (1, 'LVIV', 'LUTSK', 152),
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

ALTER
SEQUENCE ROUTING_SCHEMA.routes_id_seq RESTART WITH 100;
ALTER
SEQUENCE ROUTING_SCHEMA.route_stops_id_seq RESTART WITH 100;
ALTER
SEQUENCE ROUTING_SCHEMA.roads_id_seq RESTART WITH 100;

