-- Banking Management System - Database Setup
-- Run this in MySQL before starting the application

CREATE DATABASE IF NOT EXISTS banking_db;
USE banking_db;

-- Accounts table
CREATE TABLE IF NOT EXISTS accounts (
    account_no VARCHAR(20) PRIMARY KEY,
    holder_name VARCHAR(100) NOT NULL,
    balance DOUBLE NOT NULL DEFAULT 0.0,
    pin VARCHAR(10) NOT NULL,
    account_type VARCHAR(20) NOT NULL,
    status VARCHAR(10) DEFAULT 'active'
);

-- Transactions table
CREATE TABLE IF NOT EXISTS transactions (
    txn_id INT AUTO_INCREMENT PRIMARY KEY,
    account_no VARCHAR(20) NOT NULL,
    type VARCHAR(20) NOT NULL,
    amount DOUBLE NOT NULL,
    txn_date DATETIME DEFAULT NOW(),
    FOREIGN KEY (account_no) REFERENCES accounts(account_no)
);

-- Admin users table
CREATE TABLE IF NOT EXISTS admin_users (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL
);

-- Sample data
INSERT INTO accounts VALUES ('1001', 'R Varun Raj', 10000.00, '1234', 'Savings', 'active');
INSERT INTO accounts VALUES ('1002', 'Test User', 5000.00, '5678', 'Current', 'active');

-- Admin user: username=admin, password=admin123
-- password_hash is Java's Integer.toHexString("admin123".hashCode())
INSERT INTO admin_users (username, password_hash) VALUES ('admin', '5e75e4a');
