

-- ==========================================
-- 1. Database: user_db
-- ==========================================
 CREATE DATABASE IF NOT EXISTS user_db;

-- Chuyển sang kết nối user_db (\c user_db trong psql) trước khi chạy lệnh tạo bảng:
\c user_db
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(150),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ==========================================
-- 2. Database: inventory_db
-- ==========================================
 CREATE DATABASE IF NOT EXISTS inventory_db;

-- Chuyển sang kết nối inventory_db (\c inventory_db trong psql) trước khi chạy lệnh tạo bảng:
\c inventory_db;
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    sku VARCHAR(100) NOT NULL UNIQUE,
    import_price DECIMAL(15, 2) NOT NULL,
    sell_price DECIMAL(15, 2) NOT NULL,
    stock_quantity INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
