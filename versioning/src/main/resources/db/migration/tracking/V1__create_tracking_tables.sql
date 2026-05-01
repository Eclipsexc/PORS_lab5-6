CREATE SCHEMA IF NOT EXISTS TRACKING_SCHEMA;
SET search_path TO TRACKING_SCHEMA;

CREATE TABLE TRACKING_SCHEMA.clients
(
		id BIGSERIAL PRIMARY KEY,
		email        VARCHAR(255) NOT NULL UNIQUE,
		first_name   VARCHAR(50)  NOT NULL,
		last_name    VARCHAR(50)  NOT NULL,
		phone_number VARCHAR(20)  NOT NULL
);

CREATE TABLE TRACKING_SCHEMA.transports
(
		registration_number  VARCHAR(20) PRIMARY KEY,
		current_warehouse_id BIGINT
);

CREATE TABLE TRACKING_SCHEMA.transport_load_capacity
(
		registration_number VARCHAR(20) NOT NULL,
		shipment_type       VARCHAR(20) NOT NULL,
		capacity            INT         NOT NULL,
		PRIMARY KEY (registration_number, shipment_type),
		FOREIGN KEY (registration_number) REFERENCES TRACKING_SCHEMA.transports (registration_number)
);
