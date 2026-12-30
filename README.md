# Employee Management System

A RESTful Employee Management System developed using Java, Spring Boot, Spring Data JPA and MySQL.

## Overview

This application provides REST APIs to manage employee records. It follows a layered architecture with separate controller, service and repository layers, and uses DTOs to handle API requests and responses.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Bean Validation
- REST APIs

## Features

- Create employee records
- Retrieve all employees
- Retrieve employee details by ID
- Update employee information
- Delete employee records
- Request and response DTOs
- Input validation
- Global exception handling
- Resource not found handling

## Project Architecture

The application follows a layered architecture:

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic.
- **Repository:** Handles database operations using Spring Data JPA.
- **Entity:** Represents employee data.
- **DTO:** Transfers data between the client and application.
- **Exception:** Handles application errors centrally.

## Database Configuration

Configure the following environment variables before running the application:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Running the Project

1. Clone the repository.
2. Configure your MySQL database.
3. Set the required environment variables.
4. Open the project in your IDE.
5. Run the Spring Boot application.

## API Testing

Use Postman to test the REST API endpoints.

## Author

Adarsh Kumar

[GitHub](https://github.com/adarsh8261)

[LinkedIn](https://www.linkedin.com/in/adarsh-kumar-263aa03b7/)
