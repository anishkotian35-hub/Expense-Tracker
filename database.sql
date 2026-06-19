CREATE DATABASE expense_tracker;

USE expense_tracker;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE,
    password VARCHAR(100)
);

CREATE TABLE expenses (
    id INT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(50),
    amount DOUBLE,
    expense_date DATE
);

INSERT INTO users(username,password)
VALUES('admin','admin123');