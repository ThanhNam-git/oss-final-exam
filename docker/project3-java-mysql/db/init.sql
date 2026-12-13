CREATE DATABASE IF NOT EXISTS shop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE shop;

CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price INT NOT NULL
) DEFAULT CHARSET = utf8mb4;

INSERT INTO products (name, price) VALUES
    ('Bàn phím cơ', 850000),
    ('Chuột không dây', 320000);
