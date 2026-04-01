CREATE DATABASE dss;
USE dss;

CREATE TABLE alternatives (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    description TEXT
);

CREATE TABLE criteria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    type VARCHAR(20),
    weight DOUBLE,
    description TEXT
);

CREATE TABLE evaluations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    alternative_id INT,
    criterion_id INT,
    value DOUBLE,
    FOREIGN KEY (alternative_id) REFERENCES alternatives(id),
    FOREIGN KEY (criterion_id) REFERENCES criteria(id)
);