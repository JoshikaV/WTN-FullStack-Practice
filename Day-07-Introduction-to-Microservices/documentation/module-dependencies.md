# Module Dependencies in Student Management System

## 1. Student Module
- Stores student information such as ID, name, email, and department.
- Depends on the Department Module for department information.
- Associated with Course and Marks records.

## 2. Course Module
- Stores course details such as course ID and course name.
- Maintains relationships with students enrolled in courses.

## 3. Marks Module
- Stores marks obtained by students in different subjects.
- Depends on Student ID to identify the student associated with each marks record.

## 4. Department Module
- Stores department information such as department ID and department name.
- Can be associated with multiple students.

## Dependency Summary
- Student -> Department
- Student -> Course
- Marks -> Student
- Course -> Student

## Conclusion
All four modules operate within a single Spring Boot application and share the same application environment and database. This represents a monolithic architecture.