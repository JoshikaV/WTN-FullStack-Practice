\# Day 01 – Spring REST API Fundamentals



\## Project: Student Management System



\### Objective

Develop a Spring Boot REST API to perform CRUD operations on student records.



\### Technologies Used

\- Java

\- Spring Boot

\- Spring Web

\- Maven

\- REST API



\### Student Attributes

\- studentId

\- studentName

\- department

\- email

\- marks



\### REST API Endpoints



| Method | Endpoint | Description |

|---|---|---|

| GET | /students | Retrieve all students |

| GET | /students/{id} | Retrieve student by ID |

| POST | /students | Add a student |

| PUT | /students/{id} | Update student details |

| DELETE | /students/{id} | Delete a student |



\### Execution

Run using PowerShell:



```powershell

.\\mvnw spring-boot:run

