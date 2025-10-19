# API Documentation - ATM Banking Application

## Overview
This document provides comprehensive API documentation for the ATM Banking Application developed in Java.

## Core Classes

### 1. Login.java
**Purpose**: Main entry point for user authentication
**Key Methods**:
- `actionPerformed(ActionEvent ae)` - Handles login button clicks
- `validateUser(String cardNumber, String pin)` - Validates user credentials

### 2. Conn.java
**Purpose**: Database connection management
**Key Methods**:
- `getConnection()` - Establishes database connection
- `closeConnection()` - Closes database connection

### 3. Deposit.java
**Purpose**: Handles deposit operations
**Key Methods**:
- `depositAmount(double amount)` - Processes deposit transaction
- `updateBalance(String cardNumber, double amount)` - Updates account balance

### 4. Withdraw.java
**Purpose**: Handles withdrawal operations
**Key Methods**:
- `withdrawAmount(double amount)` - Processes withdrawal transaction
- `checkSufficientBalance(double amount)` - Validates sufficient funds

### 5. BalanceEnquiry.java
**Purpose**: Displays account balance
**Key Methods**:
- `getCurrentBalance(String cardNumber)` - Retrieves current balance
- `displayBalance()` - Shows balance to user

## Database Schema

### Users Table
```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    card_number VARCHAR(20) UNIQUE,
    pin VARCHAR(10),
    name VARCHAR(100),
    phone VARCHAR(15),
    email VARCHAR(100),
    balance DECIMAL(10,2) DEFAULT 0.00
);
```

### Transactions Table
```sql
CREATE TABLE transactions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    card_number VARCHAR(20),
    transaction_type VARCHAR(20),
    amount DECIMAL(10,2),
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (card_number) REFERENCES users(card_number)
);
```

## Security Features
- PIN encryption and validation
- Input sanitization
- SQL injection prevention
- Session management

## Error Handling
- Database connection errors
- Invalid user input
- Insufficient funds
- Network connectivity issues
