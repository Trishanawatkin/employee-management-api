# Employee Management API

A RESTful API built with Spring Boot to manage employees. Supports full CRUD operations with MySQL database integration.

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

## Features
- Create, Read, Update, Delete employees
- REST API endpoints
- MySQL database persistence

## API Endpoints
- `GET /api/employees` - Get all employees
- `GET /api/employees/{id}` - Get employee by ID
- `POST /api/employees` - Create new employee
- `PUT /api/employees/{id}` - Update employees
- `DELETE /api/employees/{id}` - Delete employee

## How to Run
1. Clone the repo
2. Update `application.properties` with your MySQL credentials
3. Run: `mvn spring-boot:run`
4. API runs on `http://localhost:8080`

## Author
Trishana Watkin