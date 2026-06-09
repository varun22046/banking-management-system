# Banking Management System

A Java-based Banking Management System developed as a lab project for Object Oriented Programming through Java Lab (Course Code: A224592).

**Student:** R Varun Raj (21911A12B8)  
**Institution:** Vidya Jyothi Institute of Technology  
**Academic Year:** 2025-26

---

## Features
- Customer login with account number and PIN
- Deposit and Withdrawal with synchronization
- Balance enquiry
- Transaction history
- Export transaction report to .txt file
- Admin panel: create/deactivate accounts, view all records

## Technologies Used
- Java (JDK 8+)
- AWT / Swing (GUI)
- JDBC + MySQL 8.0
- Multithreading & Synchronization
- OOP concepts: Inheritance, Polymorphism, Exception Handling

## Project Structure
```
src/banking/
├── Main.java
├── Account.java
├── SavingsAccount.java
├── CurrentAccount.java
├── Transaction.java
├── BankDAO.java
├── LoginFrame.java
├── DashboardFrame.java
└── AdminFrame.java
```

## Setup Instructions

### 1. Database Setup
- Install MySQL 8.0
- Run `banking_db.sql` in MySQL Workbench or terminal:
```
mysql -u root -p < banking_db.sql
```

### 2. Update DB Password
Open `src/banking/BankDAO.java` and change:
```java
private static final String PASSWORD = "your_password_here";
```
to your MySQL root password.

### 3. Add MySQL Connector
Download `mysql-connector-java-8.x.jar` and add it to your project classpath.

### 4. Run
Compile and run `Main.java`.

### Default Login Credentials
| Role | Account No | PIN |
|------|-----------|-----|
| Customer | 1001 | 1234 |
| Admin | admin | admin123 |
