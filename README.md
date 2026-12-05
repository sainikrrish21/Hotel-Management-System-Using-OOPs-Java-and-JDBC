# 🏨 Hotel Management System

A console-based **Hotel Management System** developed using Java, Object-Oriented Programming (OOP) concepts, JDBC, and MySQL. This project is designed to simplify hotel operations by managing rooms, guests, reservations, and payments through a structured and database-driven application.

## 📌 Project Overview

The Hotel Management System provides an efficient way to manage day-to-day hotel operations. It allows users to handle room availability, register guests, create and cancel bookings, and manage payments.

The application uses Java for backend logic, JDBC for database connectivity, and MySQL for storing and retrieving information.

## 🚀 Features

- **Room Management:** Add, view, and manage hotel rooms.
- **Guest Management:** Register new guests and search existing guest records.
- **Booking Management:** Create and cancel hotel reservations.
- **Room Availability:** Check room availability before confirming bookings.
- **Booking Validation:** Prevent overlapping reservations for the same room.
- **Bill Calculation:** Automatically calculate booking costs based on the duration of stay.
- **Payment Management:** Record and manage payments associated with bookings.
- **Database Integration:** Store all information permanently using MySQL.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| OOP | Object-oriented application design |
| JDBC | Database connectivity |
| MySQL | Relational database management |
| VS Code | Development environment |
| MySQL Connector/J | Java-MySQL connectivity |

## 🧠 OOP Concepts Implemented

The project uses fundamental Object-Oriented Programming concepts:

- **Encapsulation:** Organizing data and methods within classes.
- **Abstraction:** Separating database operations from application logic.
- **Modularity:** Dividing the application into separate classes and packages.
- **Reusability:** Using reusable methods and classes for different operations.

## 📂 Project Structure

```text
HotelManagementSystem/
│
├── database/
│   └── DBConnection.java
│
├── dao/
│   ├── RoomDAO.java
│   ├── GuestDAO.java
