# iCET Student Management System

A Java console-based student management system for managing student records, batches, marks, and reports.

## Features

- Add, update, view, and delete student profiles
- Manage batches and enrollment status
- Update PRF and DBMS marks
- Generate student registration, batch-wise, and industry training eligibility reports
- Display absent and not-applicable marks clearly
- Sort student registration reports by student name

## Requirements

- Java Development Kit (JDK) 17 or later

## Run the application

Open a terminal in the project folder and run:

```bash
mkdir -p out
javac -d out StudentManagementSystem.java
java -cp out StudentManagementSystem
```

On Windows PowerShell, the same commands work when a JDK is installed and available on PATH.

## Run the tests

Compile the application and its test class, then run the test class:

```bash
mkdir -p out
javac -Xlint:all -d out StudentManagementSystem.java StudentManagementSystemTest.java
java -cp out StudentManagementSystemTest
```

The tests check mark display, student registration lookup, and batch lookup.

## Continuous integration

GitHub Actions automatically compiles the Java source and runs the helper tests when changes are pushed to the `main` branch. The workflow can also be started manually and runs on a daily schedule.

## Note

The current application stores its records in in-memory arrays. Changes made while the program is running are not saved to a database or file, so they are reset when the application is restarted.
