CREATE DATABASE IF NOT EXISTS assignmate
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE assignmate;

DROP TABLE IF EXISTS tasks;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(50) NOT NULL
);

CREATE TABLE tasks (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    deadline VARCHAR(50),
    priority INT DEFAULT 0,
    complete BOOLEAN DEFAULT false,
    description TEXT,

    CONSTRAINT c_tasks_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

ALTER TABLE users ADD UNIQUE (username);

INSERT INTO users (username, password)
VALUES ('root', '111');
