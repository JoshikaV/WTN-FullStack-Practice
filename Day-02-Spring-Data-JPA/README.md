# Day 02 – Spring Data JPA and MySQL

## Objective
Build a Student Management REST API using Spring Boot, Spring Data JPA, and MySQL.

## Technologies Used
- Java 21
- Spring Boot 4.2.1
- Spring Data JPA
- MySQL 8.0
- Maven
- Postman

## Database Configuration
- Database: `studentdb`
- Table: `student`
- Hibernate: `ddl-auto=update`

## Features Implemented
- Add a student
- Get all students
- Get a student by ID
- Update student details
- Delete a student
- Search students by department
- Search students by name
- Find students with marks greater than a specified value

## Repository
Used `JpaRepository<Student, Long>` with custom query methods:
- `findByDepartment()`
- `findByStudentName()`
- `findByMarksGreaterThan()`

## Testing
Tested all eight API operations using Postman.

Postman collection: `Day-02-Spring-Data-JPA.postman_collection.json`

Screenshots are available in the `screenshots` folder.

## Database
Student records are stored in MySQL instead of an in-memory ArrayList.

## Status
Day 02 implementation and API testing completed.
