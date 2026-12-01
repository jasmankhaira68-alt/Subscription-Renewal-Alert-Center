CREATE DATABASE subscription_db;
USE subscription_db;

CREATE TABLE subscriptions (
    id INT PRIMARY KEY,
    service_name VARCHAR(100),
    plan_type VARCHAR(50),
    frequency VARCHAR(20),
    charge DOUBLE,
    activation_date DATE,
    expiry_date DATE,
    renewal_preference VARCHAR(10),
    status VARCHAR(10)
);

CREATE TABLE history (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    subscription_id INT,
    log_date DATE,
    action VARCHAR(30),
    details VARCHAR(200)
);