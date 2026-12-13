# Project 1: PHP 5.6 + Apache (image chính thức php:5.6-apache)
FROM php:5.6-apache

# Cài extension để PHP kết nối MySQL
RUN docker-php-ext-install mysqli pdo_mysql

# Copy mã nguồn vào thư mục web của Apache
COPY src/ /var/www/html/

EXPOSE 80
