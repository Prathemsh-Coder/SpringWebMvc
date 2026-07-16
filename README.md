# Spring Boot Web MVC REST API

A RESTful Employee Management System built using **Spring Boot** following industry-standard practices. This project demonstrates CRUD operations, DTO mapping, input validation, global exception handling, standardized API responses, and H2 database integration.

---

## 🚀 Features

- Employee CRUD Operations
- RESTful API Design
- DTO Pattern
- ModelMapper Integration
- Input Validation (Jakarta Validation)
- Custom Validation Annotation
- Global Exception Handling
- Global API Response Wrapper
- H2 In-Memory Database
- Layered Architecture
- Maven Build System

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- H2 Database
- ModelMapper
- Lombok
- Maven
- Jakarta Validation

---

## 📁 Project Structure

```
src
│
├── controller
├── service
├── repository
├── entity
├── dto
├── config
├── advices
├── exceptions
├── annotations
├── validators
└── SpringBootWebTutorialApplication.java
```

---

## 🏗️ Architecture

```
Client
   │
   ▼
Controller
   │
   ▼
Service
   │
   ▼
Repository
   │
   ▼
H2 Database
```

Additional Components

- DTO Layer
- ModelMapper
- Validation
- Global Exception Handler
- ResponseBodyAdvice
- Global Response Wrapper

---

## 📌 API Endpoints

### Get All Employees

```
GET /employees
```

### Get Employee By Id

```
GET /employees/{id}
```

### Create Employee

```
POST /employees
```

### Update Employee

```
PUT /employees/{id}
```

### Partial Update

```
PATCH /employees/{id}
```

### Delete Employee

```
DELETE /employees/{id}
```

---

## 📦 Request Example

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "salary": 65000,
  "age": 25,
  "active": true
}
```

---

## ✅ Successful Response

```json
{
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "salary": 65000,
    "age": 25,
    "active": true
  },
  "error": null,
  "timeStamp": "2026-07-15T18:27:54"
}
```

---

## ❌ Error Response

```json
{
  "data": null,
  "error": {
    "status": 404,
    "message": "Employee not found"
  },
  "timeStamp": "2026-07-15T18:28:31"
}
```

---

## ✔ Input Validation

The project uses Jakarta Bean Validation.

Examples:

- `@NotNull`
- `@NotBlank`
- `@Email`
- `@Positive`
- `@Size`
- `@Max`
- Custom Validation Annotation

---

## 🔍 Custom Validation

Implemented a custom validator using

```
@PrimeIntegerValidation
```

which validates whether an integer value is prime.

---

## ⚠ Global Exception Handling

Implemented using

```
@RestControllerAdvice
```

Handles exceptions like:

- ResourceNotFoundException
- MethodArgumentNotValidException
- Generic Exception

This keeps controllers clean and centralizes error handling.

---

## 🌐 Global Response Wrapper

Implemented using

```
ResponseBodyAdvice
```

Every successful API response is automatically wrapped inside

```json
{
    "data": {},
    "error": null,
    "timeStamp": ""
}
```

creating a consistent response structure across the application.

---

## 💾 Database

H2 In-Memory Database

Console:

```
http://localhost:8080/h2-console
```

Example JDBC URL

```
jdbc:h2:mem:testdb
```

---

## ▶ Running the Project

Clone the repository

```bash
git clone <repository-url>
```

Navigate into the project

```bash
cd SpringBootWebTutorialApplication
```

Run using Maven

```bash
mvn spring-boot:run
```

Or run directly from your IDE.

---

## 📚 Concepts Covered

- Spring Boot Fundamentals
- REST APIs
- Layered Architecture
- Dependency Injection
- DTO Pattern
- ModelMapper
- CRUD Operations
- Bean Validation
- Custom Validation
- Exception Handling
- ResponseBodyAdvice
- Generic Classes
- H2 Database
- Maven

---

## 🎯 Learning Outcomes

After completing this project, you will understand:

- Building REST APIs using Spring Boot
- Designing scalable layered applications
- Validating incoming requests
- Creating custom validation annotations
- Centralized exception handling
- Standardizing API responses
- Entity and DTO mapping
- Working with an H2 database
- Following clean coding practices

---

## 👨‍💻 Author

**Prathmesh Raut**

Bachelor of Engineering (Information Technology)

Spring Boot | Java | REST APIs | Backend Development

---
