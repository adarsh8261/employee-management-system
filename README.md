# Employee Management System

A RESTful Employee Management System developed using **Java, Spring Boot, Spring Data JPA and MySQL**. This backend application provides APIs to manage employee records with CRUD operations, DTO-based data transfer, input validation and centralized exception handling.

## Overview

The Employee Management System is a backend application designed to manage employee information through RESTful APIs.

It follows a layered architecture that separates HTTP request handling, business logic and database operations. Data Transfer Objects (DTOs) are used to manage incoming requests and outgoing responses.

## Features

- Create new employee records.
- Retrieve all employees.
- Retrieve employee details by ID.
- Update existing employee information.
- Delete employee records.
- Request and response DTOs for data transfer.
- Input validation using Jakarta Bean Validation.
- Centralized exception handling using `@RestControllerAdvice`.
- Custom resource-not-found exception handling.
- Database operations using Spring Data JPA and Hibernate.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming language |
| Spring Boot | Backend application framework |
| Spring Data JPA | Database access and repository abstraction |
| Hibernate | ORM implementation |
| MySQL | Relational database |
| Maven | Build and dependency management |
| Jakarta Bean Validation | Request data validation |
| REST APIs | Client-server communication |
| Postman | API testing |

## Project Architecture

The application follows a layered architecture:

```text
                 Client / Postman
                        |
                        v
                EmployeeController
                        |
                        v
                  EmployeeService
                        |
                        v
                EmployeeRepository
                        |
                        v
                    MySQL DB
```

### Package Responsibilities

- **Controller:** Handles incoming HTTP requests and returns appropriate responses.
- **Service:** Contains business logic and coordinates application operations.
- **Repository:** Handles database operations using Spring Data JPA.
- **Entity:** Represents employee data and maps it to the database.
- **DTO:** Transfers data between the client and application without exposing the entity directly.
- **Exception:** Handles application errors centrally and provides structured error responses.

## API Documentation

**Base URL:**

```text
http://localhost:8080/api/employees
```

### API Endpoints

| HTTP Method | Endpoint | Description | Success Status |
|---|---|---|---|
| POST | `/create` | Create a new employee | 201 Created |
| GET | `/get` | Retrieve all employees | 200 OK |
| GET | `/get/{id}` | Retrieve employee by ID | 200 OK |
| PUT | `/update/{id}` | Update employee information | 200 OK |
| DELETE | `/delete/{id}` | Delete an employee | 204 No Content |

### 1. Create Employee

**Endpoint:** `POST /api/employees/create`

**Request Body:**

```json
{
  "firstName": "Rahul",
  "lastName": "Sharma",
  "email": "rahul.sharma@example.com",
  "phone": "987-654-3210",
  "jobTitle": "Software Developer",
  "salary": 45000.00,
  "joiningDate": "2025-06-15"
}
```

**Success Response:** `201 Created`

```json
{
  "id": 1,
  "firstName": "Rahul",
  "lastName": "Sharma",
  "email": "rahul.sharma@example.com",
  "phone": "987-654-3210",
  "jobTitle": "Software Developer",
  "salary": 45000.00,
  "joiningDate": "2025-06-15"
}
```

### 2. Get All Employees

**Endpoint:** `GET /api/employees/get`

**Success Response:** `200 OK`

Returns a list of employee records.

```json
[
  {
    "id": 1,
    "firstName": "Rahul",
    "lastName": "Sharma",
    "email": "rahul.sharma@example.com",
    "phone": "987-654-3210",
    "jobTitle": "Software Developer",
    "salary": 45000.00,
    "joiningDate": "2025-06-15"
  }
]
```

### 3. Get Employee By ID

**Endpoint:** `GET /api/employees/get/{id}`

**Example:**

```text
GET /api/employees/get/1
```

**Success Response:** `200 OK`

Returns the employee details associated with the specified ID.

### 4. Update Employee

**Endpoint:** `PUT /api/employees/update/{id}`

**Example:**

```text
PUT /api/employees/update/1
```

**Request Body:**

```json
{
  "firstName": "Rahul",
  "lastName": "Kumar",
  "email": "rahul.kumar@example.com",
  "phone": "987-654-3210",
  "jobTitle": "Senior Software Developer",
  "salary": 55000.00,
  "joiningDate": "2025-06-15"
}
```

**Success Response:** `200 OK`

Returns the updated employee information.

### 5. Delete Employee

**Endpoint:** `DELETE /api/employees/delete/{id}`

**Example:**

```text
DELETE /api/employees/delete/1
```

**Success Response:** `204 No Content`

Returns an empty response body when the employee is successfully deleted.

## Request Validation

Employee request data is validated using Jakarta Bean Validation annotations.

The following validation rules are implemented:

| Field | Validation Rules |
|---|---|
| firstName | Cannot be blank; 2–50 characters |
| lastName | Cannot be blank; 2–50 characters |
| email | Cannot be blank; must have a valid email format |
| phone | Cannot be blank; must follow `XXX-XXX-XXXX` |
| jobTitle | Cannot be blank; 2–100 characters |
| salary | Cannot be null or negative |
| joiningDate | Cannot be null or a future date |

Invalid request data is handled through centralized exception handling.

## Exception Handling

The application implements centralized exception handling to manage application errors consistently.

Implemented exception-handling features include:

- Custom `ResourceNotFoundException` for employee records that do not exist.
- Global exception handling using `@RestControllerAdvice`.
- Validation error handling for invalid request data.
- Structured error responses through a custom `ErrorResponse` class.

## Database Configuration

The application uses MySQL as its relational database and Spring Data JPA for database operations.

Configure the following environment variables before running the application:

```properties
DB_URL=jdbc:mysql://localhost:3306/employee_management
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
```

Make sure your MySQL server is running and the database is available.

The application reads these values through environment-variable placeholders in `application.properties`.

## Getting Started

### Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK)
- Maven
- MySQL Server
- Git
- An IDE such as VS Code or IntelliJ IDEA

### Installation and Setup

**1. Clone the repository**

```bash
git clone https://github.com/adarsh8261/employee-management-system.git
```

**2. Navigate to the project directory**

```bash
cd employee-management-system
```

**3. Configure the database**

Create the MySQL database and configure the required environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

**4. Build the application**

```bash
mvn clean install
```

**5. Run the application**

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## API Testing

The REST APIs can be tested using Postman.

The following operations have been tested:

- Creating employee records.
- Retrieving all employee records.
- Retrieving employee details by ID.
- Updating employee information.
- Deleting employee records.
- Validating request data.
- Handling resource-not-found errors.

## Future Improvements

Potential enhancements for future versions:

- Authentication and authorization using Spring Security.
- Pagination and sorting.
- Automated unit and integration testing.
- API documentation using Swagger / OpenAPI.

## Author

**Adarsh Kumar**

- GitHub: [adarsh8261](https://github.com/adarsh8261)
- LinkedIn: [Adarsh Kumar](https://www.linkedin.com/in/adarsh-kumar-263aa03b7/)
