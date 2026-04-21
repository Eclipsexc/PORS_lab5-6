CREATE TABLE WAREHOUSE_SCHEMA.warehouses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    city VARCHAR(30) NOT NULL
);

CREATE TABLE WAREHOUSE_SCHEMA.warehouse_capacity (
    warehouse_id BIGINT NOT NULL,
    shipment_type VARCHAR(20) NOT NULL,
    capacity INT NOT NULL,
    PRIMARY KEY (warehouse_id, shipment_type),
    FOREIGN KEY (warehouse_id) REFERENCES WAREHOUSE_SCHEMA.warehouses(id)
);
