CREATE DATABASE IF NOT EXISTS bookstore_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE bookstore_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    author VARCHAR(255),
    price DOUBLE NOT NULL,
    quantity INT NOT NULL,
    cover_image VARCHAR(1000)
);

CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    order_date DATETIME(6),
    total_amount DOUBLE NOT NULL,
    status VARCHAR(50),
    CONSTRAINT fk_orders_user
        FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT,
    book_id BIGINT,
    quantity INT NOT NULL,
    price DOUBLE NOT NULL,
    CONSTRAINT fk_order_items_order
        FOREIGN KEY (order_id) REFERENCES orders(id),
    CONSTRAINT fk_order_items_book
        FOREIGN KEY (book_id) REFERENCES books(id)
);

INSERT INTO users (username, password, role)
SELECT 'admin', '$2a$10$RDWwlyjNgRvLNY1gtbwiEuL6KMg6u9A.e0XqeFEyHT1Fb9wfhQKj.', 'ROLE_ADMIN'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE username = 'admin'
);

INSERT INTO books (title, author, price, quantity, cover_image)
SELECT 'Lap trinh Java co ban', 'Nguyen Van A', 120000, 20,
       'https://images.unsplash.com/photo-1515879218367-8466d910aaa4'
WHERE NOT EXISTS (SELECT 1 FROM books WHERE title = 'Lap trinh Java co ban');

INSERT INTO books (title, author, price, quantity, cover_image)
SELECT 'Spring Boot thuc chien', 'Tran Thi B', 180000, 15,
       'https://images.unsplash.com/photo-1532012197267-da84d127e765'
WHERE NOT EXISTS (SELECT 1 FROM books WHERE title = 'Spring Boot thuc chien');

INSERT INTO books (title, author, price, quantity, cover_image)
SELECT 'Co so du lieu MySQL', 'Le Van C', 95000, 30,
       'https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c'
WHERE NOT EXISTS (SELECT 1 FROM books WHERE title = 'Co so du lieu MySQL');

INSERT INTO books (title, author, price, quantity, cover_image)
SELECT 'Thiet ke Web voi HTML CSS', 'Pham Thi D', 85000, 25,
       'https://images.unsplash.com/photo-1498050108023-c5249f4df085'
WHERE NOT EXISTS (SELECT 1 FROM books WHERE title = 'Thiet ke Web voi HTML CSS');

INSERT INTO books (title, author, price, quantity, cover_image)
SELECT 'Spring Security can ban', 'Hoang Van E', 150000, 12,
       'https://images.unsplash.com/photo-1555949963-aa79dcee981c'
WHERE NOT EXISTS (SELECT 1 FROM books WHERE title = 'Spring Security can ban');

INSERT INTO books (title, author, price, quantity, cover_image)
SELECT 'Tri tue nhan tao ung dung', 'Do Thi F', 210000, 10,
       'https://images.unsplash.com/photo-1677442136019-21780ecad995'
WHERE NOT EXISTS (SELECT 1 FROM books WHERE title = 'Tri tue nhan tao ung dung');
