# Day 01 – Spring REST API Fundamentals

## Project: Student Management System

### Objective
Develop a Spring Boot REST API application to perform CRUD operations on student records.

### Technologies Used
- Java
- Spring Boot
- Spring Web
- Maven
- REST API
- Postman / PowerShell

### Student Attributes
- studentId
- studentName
- department
- email
- marks

### REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/students` | Retrieve all students |
| GET | `/students/{id}` | Retrieve student by ID |
| POST | `/students` | Add a new student |
| PUT | `/students/{id}` | Update student details |
| DELETE | `/students/{id}` | Delete a student |

### Project Structure
```text
Day-01-Spring-REST/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── .gitignore
├── pom.xml
├── mvnw
└── mvnw.cmd
```

### Execution
Run the application using:

```bash
./mvnw spring-boot:run
```

Base URL: `http://localhost:8081`

### Testing
All five CRUD endpoints were tested successfully using Postman.

The exported Postman collection is included:
Day-01-Spring-REST.postman_collection.json

### Note
This version uses an in-memory ArrayList. Data is lost when the application restarts. Database integration will be implemented in a later exercise.
