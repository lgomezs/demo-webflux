CREATE SCHEMA IF NOT EXISTS sales;

-- =========================================
-- TABLA: sales.customer
-- =========================================
CREATE TABLE sales.customer (
                                id BIGSERIAL PRIMARY KEY,
                                first_name VARCHAR(100) NOT NULL,
                                last_name VARCHAR(100) NOT NULL,
                                email VARCHAR(150) UNIQUE NOT NULL,
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =========================================
-- TABLA: sales.order_customer
-- =========================================
CREATE TABLE sales.order_customer (
                                      id BIGSERIAL PRIMARY KEY,
                                      customer_id BIGINT NOT NULL,
                                      order_number VARCHAR(50) NOT NULL,
                                      total_amount NUMERIC(12,2) NOT NULL,
                                      status VARCHAR(30) NOT NULL,
                                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                      CONSTRAINT fk_order_customer
                                          FOREIGN KEY (customer_id)
                                              REFERENCES sales.customer(id)
                                              ON DELETE CASCADE
);

-- =========================================
-- INSERT customers
-- =========================================
INSERT INTO sales.customer (first_name, last_name, email)
VALUES
    ('Luis', 'Gomez', 'luis.gomez@email.com'),
    ('Ana', 'Torres', 'ana.torres@email.com'),
    ('Carlos', 'Ramirez', 'carlos.ramirez@email.com');

-- =========================================
-- INSERT orders
-- =========================================
INSERT INTO sales.order_customer (customer_id, order_number, total_amount, status)
VALUES
    (1, 'ORD-001', 150.50, 'CREATED'),
    (1, 'ORD-002', 250.00, 'PAID'),
    (2, 'ORD-003', 99.99, 'CREATED');