# Day 08 - Microservices Architecture



## Overview

Converted the Student Management monolithic application into three independent Spring Boot microservices.



## Services



| Service | Port | Database |

|---|---:|---|

| Student-Service | 8081 | student_service_db |

| Course-Service | 8082 | course_service_db |

| Marks-Service | 8083 | marks_service_db |



## Architecture

Each service has its own:

- Spring Boot application

- REST Controller

- Service layer

- JPA Repository

- Entity model

- MySQL database



## API Endpoints



### Student Service

Base URL: `http://localhost:8081/api/students`



- POST - Create student

- GET - Retrieve all students

- GET /{id} - Retrieve student by ID

- PUT /{id} - Update student

- DELETE /{id} - Delete student



### Course Service

Base URL: `http://localhost:8082/api/courses`



- POST - Create course

- GET - Retrieve all courses

- GET /{id} - Retrieve course by ID

- PUT /{id} - Update course

- DELETE /{id} - Delete course



### Marks Service

Base URL: `http://localhost:8083/api/marks`



- POST - Create marks

- GET - Retrieve all marks

- GET /{id} - Retrieve marks by ID

- GET /student/{studentId} - Retrieve marks by student ID

- PUT /{id} - Update marks

- DELETE /{id} - Delete marks



## Technologies

- Java

- Spring Boot

- Spring Data JPA

- MySQL

- Maven

- REST APIs

- Postman



## Testing

Tested the CRUD operations of all three services using Postman.


