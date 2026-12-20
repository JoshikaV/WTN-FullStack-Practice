# Day 04 – Exception Handling and REST API Validation

## Overview
Implemented custom exception handling and input validation in the Spring Boot Student Management REST API.

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Jakarta Bean Validation
- Postman
- Maven

## Features Implemented
- Custom exceptions:
  - StudentNotFoundException
  - DuplicateStudentException
  - InvalidMarksException
- Global exception handling using `@RestControllerAdvice` and `@ExceptionHandler`.
- Student name validation using `@NotBlank`.
- Email validation using `@NotBlank` and `@Email`.
- Marks validation using `@DecimalMin` and `@DecimalMax`.
- Request validation using `@Valid`.
- Duplicate email detection.
- Appropriate HTTP error responses.

## API Testing
Tested using Postman:
- Add valid student
- Blank student name
- Invalid email
- Marks below 0
- Marks above 100
- Duplicate student email
- Get non-existing student
- Update non-existing student
- Delete non-existing student
- Get all students

## Project Files
- `src/` – Application source code
- `screenshots/` – Postman test screenshots
- `Day-04-Exception-Handling.postman_collection.json` – Postman collection

## How to Run
Set the MySQL password environment variable:

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

Application runs on port **8084**.