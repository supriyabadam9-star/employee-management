# Employee Management System

A full-stack CRUD web application built with Spring Boot, Spring Data JPA, and MySQL. It lets you add, view, edit, and delete employees from a browser, and it rejects duplicate emails.

## Features

- Add, edit, and delete employees
- Employee list loaded from a MySQL database
- Newest employees shown first
- Duplicate email check (backend validation with a popup message)
- REST API with JSON responses

## Technologies Used

- Java 21
- Spring Boot (Spring Web MVC, Spring Data JPA)
- MySQL
- HTML, CSS, JavaScript (Fetch API)
- Maven
- VS Code

## Project Structure

```
src/main/java/com/example/employee_management
├── controller   -> EmployeeRestController (REST API)
├── entity       -> Employee
├── repository   -> EmployeeRepository
├── service      -> EmployeeService
└── EmployeeManagementApplication.java

src/main/resources
├── static/index.html        -> Frontend page
└── application.properties   -> Database configuration
```

## Prerequisites

- Java 21 (JDK)
- MySQL Server installed and running
- VS Code with the Extension Pack for Java

## Setup and Run

1. Open MySQL and create the database (use the same name as in `application.properties`):

   ```sql
   CREATE DATABASE employee_db;
   ```

2. Open `src/main/resources/application.properties` and set your MySQL details:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
   spring.datasource.username=YOUR_USERNAME
   spring.datasource.password=YOUR_PASSWORD
   spring.jpa.hibernate.ddl-auto=update
   ```

3. Open the project in VS Code.
4. Open `EmployeeManagementApplication.java` and click **Run Java**.
5. Wait for `Started EmployeeManagementApplication` in the terminal.
6. Open **http://localhost:8080** in your browser.

## REST API Endpoints

| Method | URL                    | Description                    |
|--------|------------------------|--------------------------------|
| GET    | /api/employees         | Get all employees              |
| GET    | /api/employees/{id}    | Get one employee               |
| POST   | /api/employees         | Add an employee                |
| PUT    | /api/employees/{id}    | Update an employee             |
| DELETE | /api/employees/{id}    | Delete an employee             |

Adding or updating an employee with an email that already exists returns `409 Conflict`.

## How It Works

Browser (index.html) -> REST Controller -> Service -> Repository -> MySQL

## Author

Badam Dollambika Supriya