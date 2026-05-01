CREATE SCHEMA IF NOT EXISTS SHIPMENT_SCHEMA;
SET search_path TO SHIPMENT_SCHEMA;

-- CLOSED shipments
INSERT INTO SHIPMENT_SCHEMA.shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status,
                                       current_warehouse_id, current_transport_id, next_warehouse_id, sent_at)
VALUES ('11111111-1111-1111-1111-111111111111', 1, 2, 1, 'SMALL', 'CLOSED', NULL, NULL, NULL, CURRENT_TIMESTAMP),
       ('22222222-2222-2222-2222-222222222222', 3, 4, 2, 'MEDIUM', 'CLOSED', NULL, NULL, NULL, CURRENT_TIMESTAMP),
       ('33333333-3333-3333-3333-333333333333', 5, 6, 5, 'LIGHT', 'CLOSED', NULL, NULL, NULL, CURRENT_TIMESTAMP),
       ('44444444-4444-4444-4444-444444444444', 7, 8, 7, 'LARGE', 'CLOSED', NULL, NULL, NULL, CURRENT_TIMESTAMP);

-- PENDING shipments
INSERT INTO SHIPMENT_SCHEMA.shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status,
                                       current_warehouse_id, current_transport_id, next_warehouse_id, sent_at)
VALUES ('55555555-5555-5555-5555-555555555555', 2, 3, 1, 'SMALL', 'PENDING', 1, NULL, 4, CURRENT_TIMESTAMP),
       ('66666666-6666-6666-6666-666666666666', 4, 5, 2, 'LIGHT', 'PENDING', 8, NULL, 7, CURRENT_TIMESTAMP),
       ('77777777-7777-7777-7777-777777777777', 6, 7, 3, 'MEDIUM', 'PENDING', 4, NULL, 11, CURRENT_TIMESTAMP);

-- READY_FOR_TRANSIT shipments
INSERT INTO SHIPMENT_SCHEMA.shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status,
                                       current_warehouse_id, current_transport_id, next_warehouse_id, sent_at)
VALUES ('88888888-8888-8888-8888-888888888888', 8, 9, 4, 'SMALL', 'READY_FOR_TRANSIT', 1, NULL, 3, CURRENT_TIMESTAMP),
       ('99999999-9999-9999-9999-999999999999', 10, 11, 6, 'LARGE', 'READY_FOR_TRANSIT', 6, NULL, 7, CURRENT_TIMESTAMP);

-- IN_TRANSIT shipments
INSERT INTO SHIPMENT_SCHEMA.shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status,
                                       current_warehouse_id, current_transport_id, next_warehouse_id, sent_at)
VALUES ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 1, 12, 1, 'LIGHT', 'IN_TRANSIT', NULL, 'AA1234BB', 4,
        CURRENT_TIMESTAMP),
       ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 3, 5, 2, 'MEDIUM', 'IN_TRANSIT', NULL, 'OR3456TU', 7,
        CURRENT_TIMESTAMP),
       ('cccccccc-cccc-cccc-cccc-cccccccccccc', 7, 9, 3, 'SMALL', 'IN_TRANSIT', NULL, 'KA9012NO', 11,
        CURRENT_TIMESTAMP),
       ('dddddddd-dddd-dddd-dddd-dddddddddddd', 12, 10, 7, 'LIGHT', 'IN_TRANSIT', NULL, 'BC5678KM', 5,
        CURRENT_TIMESTAMP);

-- DELIVERED shipments
INSERT INTO SHIPMENT_SCHEMA.shipments (shipment_uuid, sender_id, receiver_id, route_id, type, shipment_status,
                                       current_warehouse_id, current_transport_id, next_warehouse_id, sent_at)
VALUES ('eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 11, 1, 8, 'MEDIUM', 'DELIVERED', 10, NULL, NULL, CURRENT_TIMESTAMP),
       ('ffffffff-ffff-ffff-ffff-ffffffffffff', 9, 2, 5, 'SMALL', 'DELIVERED', 4, NULL, NULL, CURRENT_TIMESTAMP);
