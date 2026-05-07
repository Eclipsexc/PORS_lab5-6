CREATE SCHEMA IF NOT EXISTS SHIPMENT_SCHEMA;
SET search_path TO SHIPMENT_SCHEMA;

CREATE TABLE SHIPMENT_SCHEMA.shipments
(
		shipment_uuid UUID PRIMARY KEY,
		sender_id            BIGINT      NOT NULL,
		receiver_id          BIGINT      NOT NULL,
		route_id             BIGINT      NOT NULL,
		type                 VARCHAR(20) NOT NULL,
		shipment_status      VARCHAR(30) NOT NULL,
		current_warehouse_id BIGINT,
		current_transport_id VARCHAR(20),
		next_warehouse_id    BIGINT,
		sent_at              TIMESTAMP   NOT NULL
);
