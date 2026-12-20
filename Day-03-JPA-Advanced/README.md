# Day 03 – Advanced Spring Data JPA

## Overview
Implemented advanced Spring Data JPA concepts using Spring Boot and MySQL.

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Hibernate
- Postman
- Maven

## Features Implemented

### 1. Pagination and Sorting
- Retrieve students using pagination.
- Sort students by name.
- Sort students by marks in ascending and descending order.
- Retrieve students by department.

### 2. Entity Relationships
- One-to-One: Student and Address.
- One-to-Many: Department and Students.
- Many-to-Many: Students and Courses.

### 3. Custom JPQL Queries
- Retrieve students with marks greater than a specified value.
- Retrieve students by department using JPQL.

## API Testing
All implemented endpoints were tested using Postman.

Screenshots of successful API responses are available in the `screenshots` folder.

## Database
MySQL database: `studentdb`

Application port: `8083`

## How to Run

1. Configure the MySQL database.
2. Set the `DB_PASSWORD` environment variable.
3. Run the application:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

## Status
Day 03 Advanced JPA exercises completed and tested.