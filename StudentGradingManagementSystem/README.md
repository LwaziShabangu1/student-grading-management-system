# Student and Grading Management System

A Java desktop application for managing student records, courses, course enrolments and academic grades. The system provides separate administrator and student login workflows, student result viewing, and academic reporting.

## Overview

The Student and Grading Management System is built with Java Swing for its graphical user interface and MySQL for persistent data storage. It uses JDBC to communicate with the database and separates application responsibilities across model, controller, view, and database packages.

Administrators can manage student and course information, enrol students in courses, record grades and view reports. Students can log in to a portal to view their course results.

## Features

### Administrator features
- Secure login using an administrator account.
- Register, view, update and delete student records.
- Add, view, update and delete courses.
- Enrol students in courses.
- Manage student course enrolments.
- Record, update and delete student marks.
- Search for students by student ID.
- View student grade reports.
- Create student login accounts.

### Student features
- Log in using a student account.
- View enrolled courses.
- View marks and calculated letter grades.
- Refresh academic results from the database.
- Log out of the student portal.

### Grading
The application calculates letter grades from recorded marks using the following scale:

| Marks | Grade |
|---:|:---:|
| 80–100 | A |
| 70–79 | B |
| 60–69 | C |
| 50–59 | D |
| Below 50 | F |

Marks are validated to ensure they fall between 0 and 100 when grades are added or updated.

### Data structures and algorithms
The project includes implementations of:
- **Binary Search:** searches for a student by student ID. The student records are sorted by ID before the search is performed.
- **Bubble Sort:** sorts student records alphabetically by first name.
- **Merge Sort:** sorts student records alphabetically by first name.

## Technology stack

- **Programming language:** Java
- **Desktop GUI:** Java Swing
- **Database:** MySQL
- **Database connectivity:** JDBC
- **Password handling:** PBKDF2-based password hashing with a per-account random salt
- **Development environment:** NetBeans IDE

## Project structure

```text
StudentGradingManagementSystem/
└── src/
    ├── algorithms/
    │   ├── BinarySearch.java
    │   ├── BubbleSort.java
    │   └── MergeSort.java
    │
    ├── controller/
    │   ├── CourseController.java
    │   ├── EnrollmentController.java
    │   ├── GradeController.java
    │   ├── StudentController.java
    │   └── UserController.java
    │
    ├── database/
    │   └── DBConnection.java
    │
    ├── model/
    │   ├── Course.java
    │   ├── Enrollment.java
    │   ├── Grade.java
    │   ├── Student.java
    │   └── User.java
    │
    ├── studentgradingmanagementsystem/
    │   ├── CreateAdmin.java
    │   └── Main.java
    │
    └── view/
        ├── CourseForm.java
        ├── Dashboard.java
        ├── EnrollmentForm.java
        ├── GradeForm.java
        ├── LoginForm.java
        ├── ReportForm.java
        ├── StudentForm.java
        ├── StudentPortal.java
        ├── StudentRegistrationForm.java
        └── StudentSearch.java
```

## Getting started

### Prerequisites

Install or prepare the following:

- Java Development Kit (JDK).
- NetBeans IDE or another Java IDE.
- MySQL Server. XAMPP can be used to run a local MySQL/MariaDB service.
- MySQL Connector/J JDBC driver compatible with your MySQL server and Java version.

### 1. Clone the repository

```bash
git clone https://github.com/LwaziShabangu1/student-grading-management-system.git
cd student-grading-management-system
```

### 2. Set up the database

Start your local MySQL service and create a database named:

```sql
CREATE DATABASE student_grading_db;
```

The application expects the following tables and columns:

- `students`: `student_id`, `first_name`, `last_name`, `email`
- `courses`: `course_id`, `course_code`, `course_name`, `credits`
- `enrollments`: `enrollment_id`, `student_id`, `course_id`
- `grades`: `grade_id`, `enrollment_id`, `marks`
- `users`: `user_id`, `username`, `password_hash`, `password_salt`, `role`, `student_id`

**Important:** A database creation/schema SQL script is not included in the current project files. The database and required tables must be created before running the application. The listed columns are based on the SQL statements used by the application source code.

### 3. Configure database connectivity

Open:

```text
src/database/DBConnection.java
```

The current configuration uses:

```java
private static final String URL =
    "jdbc:mysql://localhost:3306/student_grading_db";

private static final String USER = "root";

private static final String PASSWORD = "";
```

Update the username and password to match your local MySQL configuration.

The source currently loads the legacy driver class:

```java
Class.forName("com.mysql.jdbc.Driver");
```

If you use a newer MySQL Connector/J version, update this to:

```java
Class.forName("com.mysql.cj.jdbc.Driver");
```

Add the MySQL Connector/J JAR to the project's libraries/classpath in NetBeans.

### 4. Open and run the application

1. Open the project source in NetBeans.
2. Confirm that the JDK and MySQL Connector/J library are configured.
3. Confirm that MySQL is running and the database tables have been created.
4. Run the main class:

```text
studentgradingmanagementsystem.Main
```

The application checks the database connection and opens the login window when the connection succeeds.

### 5. Create an administrator account

The project includes a separate administrator-account creation class:

```text
studentgradingmanagementsystem.CreateAdmin
```

Run this class to create an administrator account. Enter the desired username and password when prompted.

After creating the administrator account, launch `Main` and log in through the application.

## Database configuration and security

- Do not commit real database credentials or private user records.
- The current database connection settings are hardcoded in `DBConnection.java`; move credentials to a safer configuration method before deployment or wider distribution.
- The application hashes passwords using PBKDF2 with a random salt. Review the iteration count and cryptographic configuration before production use.
- Use appropriate database permissions instead of a database administrator account for routine application access.
- The database schema is not supplied as a SQL file in this repository yet.

## Project notes and limitations

- The supplied source archive contains Java source files and a manifest, but does not include a database schema script or the MySQL Connector/J library.
- The current JDBC connection settings assume a local MySQL service and a database named `student_grading_db`.
- The administrator dashboard and student portal are separate interfaces selected according to the authenticated account role.
- Grade letters are calculated from marks in the report and student portal views.

## Purpose

This project demonstrates Java desktop application development, object-oriented programming, relational database connectivity, CRUD operations, user authentication, academic record management, and the implementation of searching and sorting algorithms.

---

**Project:** Student and Grading Management System  
**Repository owner:** [LwaziShabangu1](https://github.com/LwaziShabangu1)
