-- Chạy tự động lần đầu container MySQL khởi tạo
CREATE DATABASE IF NOT EXISTS qlsv CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE qlsv;

CREATE TABLE IF NOT EXISTS sinhvien (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ho_ten VARCHAR(100) NOT NULL,
    lop VARCHAR(50) NOT NULL
) DEFAULT CHARSET = utf8mb4;

INSERT INTO sinhvien (ho_ten, lop) VALUES
    ('Nguyễn Văn A', 'CNTT1'),
    ('Trần Thị B', 'CNTT2');
