# 🏨 Hotel Management System

A console-based Hotel Management System developed using **Java, Object-Oriented Programming (OOP), JDBC, and MySQL**. The application allows users to manage hotel rooms, register guests, make room bookings, cancel reservations, and process payments through a menu-driven interface.

The project uses MySQL for persistent data storage and JDBC to establish communication between the Java application and the database.

---

## 📌 Project Objectives

- Develop a hotel management application using Java.
- Apply Object-Oriented Programming concepts in a real-world project.
- Integrate Java with MySQL using JDBC.
- Simplify room management, guest registration, and booking operations.
- Maintain booking and payment records in a database.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| MySQL | Database management |
| JDBC | Java-MySQL connectivity |
| VS Code | Development environment |
| MySQL Connector/J | JDBC driver for MySQL |

---

## ✨ Features

### 1. Room Management
- Display all hotel rooms.
- View room numbers, types, and prices.
- Check room availability for a selected date range.

### 2. Guest Management
- Register new guests.
- Store guest information, including name, phone number, and email.
- View all registered guests.
- Search guests using their unique IDs.

### 3. Booking Management
- Book rooms for registered guests.
- Select check-in and check-out dates.
- Automatically calculate the total booking amount based on the number of nights.
- Prevent overlapping bookings for the same room.
- View all booking records.
- Cancel existing bookings.

### 4. Payment Management
- Process payments for bookings.
- Support different payment methods, including Cash, UPI, and Card.
- Maintain payment records.
- View all payment details.

### 5. Database Integration
- Store room, guest, booking, and payment information in MySQL.
- Retrieve previously stored records when the application starts.
- Maintain data even after the application is closed.

---

## 🧠 OOP Concepts Used

The project demonstrates the following Object-Oriented Programming concepts:

**1. Encapsulation**

Data members in classes such as `Room`, `Guest`, `Booking`, and `Payment` are declared private and accessed through public methods.

**2. Abstraction**

Database operations are separated from the main application logic through DAO (Data Access Object) classes.

**3. Association and Composition**

The `Booking` class maintains references to the corresponding `Guest` and `Room` objects. The `Hotel` class manages collections of rooms, guests, bookings, and payments.

---

## 📂 Project Structure

```text
Hotel Management System/
│
├── .vscode/
│   └── settings.json
│
├── lib/
│   └── mysql-connector-j.jar
│
├── src/
│  