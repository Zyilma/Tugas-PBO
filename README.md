# 👋 Welcome to My Object-Oriented Programming (OOP) Repository!

Hello and welcome! This repository hosts my Java assignments focused on mastering **Object-Oriented Programming (OOP)**. Inside, you will find practical implementations covering fundamental concepts such as Encapsulation, Inheritance, Abstraction, and Polymorphism.

---

## 🗂️ Repository Contents

* **`Array and ArrayList/`** – Banking system simulation focusing on basic OOP concepts and encapsulation.
* **`Inheritance and Polymorphism/`** – Geometry calculator demonstrating inheritance, abstraction, and polymorphism.
* **`GUI/`** – Reading catalog app built with Java Swing, demonstrating GUI layouts, event handling, and object-based data management.
* **`Thread & Database/`** – The reading catalog connected to MySQL through JDBC and the DAO pattern, with database work running on background threads.


---

## 🔍 Module Overview

### 1. 💳 Banking System (`Array and ArrayList`)
This module simulates a fundamental banking environment to illustrate encapsulation and static properties.

* **`Bank.java`**: Manages account balances securely using private fields. Provides public getter and setter methods (`getBalance()`, `deposit()`, `withdraw()`). Tracks global metrics across instances via `bankName` and `totalAccounts`.
* **`BankDemo.java`**: Serves as the application driver featuring an interactive command-line menu for user interactions.

---

### 2. 📐 Geometry Shape Engine (`Inheritance and Polymorphism`)
This module highlights class hierarchies and method dynamic dispatching through geometric calculations.

* **`Bentuk.java`**: The base class establishing foundational attributes like `warna` (color).
* **`BujurSangkar.java`**: Extends `Bentuk` to represent a square and calculates its total area ($sisi \times sisi$).
* **`Lingkaran.java`**: Subclass representing a circle, implementing dynamic area computation using $PHI \times r^2$.
* **`Silinder.java`**: Extends `Lingkaran` to model a cylinder and computes its volume using the parent base area ($\text{Base Area} \times h$).
* **`Main.java`**: The main execution script allowing interactive input for shape parameters and output generation.

---

### 3. 🖥️ Reading Catalog GUI (`GUI`)
A Java Swing app ("MyShelf") for tracking books, comics, and films with their status, rating, and progress.

* **`KatalogBacaan.java`**: The main window. Includes an input form, a card list with progress bars, title search, status filters, and a Soft Indigo & Periwinkle theme.

---

### 4. 🧵 Thread & Database (`Thread & Database`)
This module keeps the interface responsive while reading and writing data in MySQL.

* **`Bacaan.java`**: Model class holding one reading item (id, title, category, status, rating, progress).
* **`DBUtil.java`**: Handles the database connection and setup.
* **`BacaanDAO.java`**: Contains the SQL operations (create, read, update, delete) using `PreparedStatement`.
* **`KatalogBacaanThread.java`**: Swing GUI that runs each database operation on a background `Thread`, disables buttons while busy, shows a status message, and updates the screen through `SwingUtilities.invokeLater`.

---

## 🚀 How to Use & Execute

Follow these instructions to clone, compile, and run the programs on your local machine.

### Prerequisites
* **Java Development Kit (JDK 11 or newer)** installed on your machine.
* Terminal, Command Prompt, or VS Code integrated terminal.
* **MySQL / MariaDB** (for example through XAMPP) and **MySQL Connector/J**, for the database module.

### Steps to Run

1. **Clone the Repository**
   ```bash
   git clone https://github.com/Zyilma/Tugas-PBO.git
   cd Tugas-PBO
   ```

2. **Running Module 1 (Bank System)**
   ```bash
   cd "Array and ArrayList"
   javac Bank.java BankDemo.java
   java BankDemo
   ```

3. **Running Module 2 (Geometry Engine)**
   ```bash
   cd "../Inheritance and Polymorphism"
   javac *.java
   java Main
   ```

4. **Running Module 4 (Thread & Database)**

   Start MySQL, then adjust the database name, user, and password in `DBUtil.java`. From the folder that contains `src/` and `lib/` (Windows):
   ```bash
   javac -d out -sourcepath . src/GUI/KatalogBacaanThread.java
   java -cp "out;lib/mysql-connector-j-26.10.0.jar" src.GUI.KatalogBacaanThread
   ```

---
*Created as part of the Object-Oriented Programming Course.*
