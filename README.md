
# 🎓 Student Management System

## 📌 Project Overview

The Student Management System is a Java-based application that manages student records using Core Java, JDBC, and MySQL. It allows users to perform CRUD (Create, Read, Update, Delete) operations on student information.

## 🚀 Features

- ➕ Add new student records
- 📋 View all student records
- 🔍 Search student details
- ✏️ Update student information
- ❌ Delete student records
- 🔗 Connect to MySQL using JDBC
- 💾 Store and manage student data in a database

## 🛠️ Technologies Used

- ☕ Core Java
- 🔌 JDBC (Java Database Connectivity)
- 🗄️ MySQL
- 💻 Eclipse IDE
- 📦 MySQL Connector/J 9.5.0

## 📂 Project Structure

```text
StudentRecords/
│
├── .settings/
├── src/
│   └── main/
│       └── java/
│           └── Student_Records/
│               ├── DBConnection.java
│               ├── Student.java
│               ├── StudentDAO.java
│               └── StudentMain.java
│
├── build/
│   └── classes/
│       └── com/
│           └── Student_Records/
│               ├── DBConnection.class
│               ├── Student.class
│               ├── StudentDAO.class
│               └── StudentMain.class
│
├── .classpath
├── .project
└── mysql-connector-j-9.5.0.jar
```

## ⚙️ Requirements

- Java Development Kit (JDK)
- Eclipse IDE or another Java IDE
- MySQL Server
- MySQL Connector/J

## ▶️ How to Run the Project

1. Clone or download this repository.
2. Open Eclipse IDE.
3. Import the project into Eclipse.
4. Install and start MySQL Server.
5. Create the required database and student table.
6. Update the database connection details in `DBConnection.java`.
7. Add MySQL Connector/J to the project's build path.
8. Run `StudentMain.java`.
9. Use the application to manage student records.

## 🗄️ Database Configuration

Update the database URL, username, and password in `DBConnection.java` according to your MySQL configuration.

Example:

```java
String url = "jdbc:mysql://localhost:3306/studentdb";
String username = "root";
String password = "your_password";
```

Create the database before running the application:

```sql
CREATE DATABASE studentdb;
```

Make sure the database name and table structure match your Java code.

## 🔄 CRUD Operations

| Operation | Description |
|-----------|-------------|
| Create | Add new student records |
| Read | Display student information |
| Update | Modify existing student details |
| Delete | Remove student records |

## 🎯 Project Objective

The objective of this project is to practice Core Java, object-oriented programming, JDBC connectivity, SQL queries, and database management by building a practical student record management application.

## 👨‍💻 Developer

**Sachin Waghmare**

- GitHub: [Sachinwaghmare7](https://github.com/Sachinwaghmare7)

## 📂 Repository

[Student Management System – GitHub](https://github.com/Sachinwaghmare7/StudentRecords)

---

⭐ If you find this project useful, feel free to explore the repository!
