# Day 05 - Spring Testing and Mocking

## Objective
Implement unit testing using JUnit 5 and Mockito, and integration testing of REST APIs using MockMvc.

## Technologies Used
- Java 21
- Spring Boot
- Maven
- JUnit 5
- Mockito
- Spring Boot Test
- MockMvc

## Implementation

### 1. StudentService Unit Tests
Created `StudentServiceTest.java` to test:
- Creating a student
- Retrieving a student by ID
- Handling a student not found exception
- Deleting a student

Used:
- `@Mock`
- `@InjectMocks`
- `when()`
- `thenReturn()`
- `verify()`
- `assertEquals()`
- `assertThrows()`

### 2. StudentController Integration Tests
Created `StudentControllerTest.java` using `@WebMvcTest` and MockMvc.

Tested:
- GET all students
- GET student by ID
- POST a new student
- DELETE a student

## Test Execution

Run all tests using:

```bash
./mvnw test

## Test Results

| Test Class | Tests | Failures | Errors |
|---|---:|---:|---:|
| StudentServiceTest | 4 | 0 | 0 |
| StudentControllerTest | 4 | 0 | 0 |
| StudentManagementApplicationTests | 1 | 0 | 0 |
| **Total** | **9** | **0** | **0** |

**Build Status:** SUCCESS