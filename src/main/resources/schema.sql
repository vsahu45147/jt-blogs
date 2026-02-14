-- Active: 1754226890206@@127.0.0.1@3306@jt_blogs
CREATE TABLE blogs IF NOT EXISTS(
    id INT PRIMARY KEY AUTO_INCREMENT,
    heading TINYTEXT,
    description TEXT;
)