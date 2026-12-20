
package com.wtn.student_management;

import com.wtn.student_management.model.Student;
import com.wtn.student_management.repository.StudentRepository;

import com.wtn.student_management.model.Department;
import com.wtn.student_management.repository.DepartmentRepository;

import com.wtn.student_management.model.Course;
import com.wtn.student_management.repository.CourseRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import jakarta.validation.Valid;

import java.util.List;

import com.wtn.student_management.exception.StudentNotFoundException;

import com.wtn.student_management.exception.DuplicateStudentException;
import org.springframework.http.HttpStatus;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;

    public StudentController(
            StudentRepository studentRepository,
            DepartmentRepository departmentRepository,
            CourseRepository courseRepository) {

        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
    Student student = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(
                    "Student not found with ID: " + id));

    return ResponseEntity.ok(student);
}
    // Add student with validation
   @PostMapping
public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {

    if (studentRepository.existsByEmail(student.getEmail())) {
        throw new DuplicateStudentException(
                "A student with this email already exists: " + student.getEmail());
    }

    Student savedStudent = studentRepository.save(student);
    return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
}

    // Update student with validation
   @PutMapping("/{id}")
public ResponseEntity<Student> updateStudent(
        @PathVariable Long id,
        @Valid @RequestBody Student updatedStudent) {

    Student existingStudent = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(
                    "Student not found with ID: " + id));

    updatedStudent.setStudentId(id);

    return ResponseEntity.ok(studentRepository.save(updatedStudent));
}

    @DeleteMapping("/{id}")
public ResponseEntity<String> deleteStudent(@PathVariable Long id) {

    Student student = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(
                    "Student not found with ID: " + id));

    studentRepository.delete(student);

    return ResponseEntity.ok("Student deleted successfully");
}
    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(@PathVariable String department) {
        return studentRepository.findByDepartment(department);
    }

    @GetMapping("/name/{name}")
    public List<Student> getByName(@PathVariable String name) {
        return studentRepository.findByStudentName(name);
    }

    @GetMapping("/marks-greater-than/{marks}")
    public List<Student> getByMarks(@PathVariable double marks) {
        return studentRepository.findByMarksGreaterThan(marks);
    }

    // Pagination
    @GetMapping("/page")
    public Page<Student> getStudentsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findAll(pageable);
    }

    // Sorting
    @GetMapping("/sort/name")
    public List<Student> sortByName() {
        return studentRepository.findAll(Sort.by("studentName"));
    }

    @GetMapping("/sort/marks")
    public List<Student> sortByMarks() {
        return studentRepository.findAll(Sort.by("marks"));
    }

    @GetMapping("/sort/marks/descending")
    public List<Student> sortByMarksDescending() {
        return studentRepository.findAll(
                Sort.by(Sort.Direction.DESC, "marks"));
    }

    // One-to-One relationship
    @PostMapping("/with-address")
    public Student addStudentWithAddress(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // One-to-Many relationship
    @PostMapping("/department-with-students")
    public Department addDepartmentWithStudents(@RequestBody Department department) {

        for (Student student : department.getStudents()) {
            student.setDepartmentEntity(department);
        }

        return departmentRepository.save(department);
    }

    // Many-to-Many relationship
    @PostMapping("/{studentId}/courses")
    public Student addCoursesToStudent(
            @PathVariable Long studentId,
            @RequestBody List<Long> courseIds) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<Course> courses = courseRepository.findAllById(courseIds);
        student.getCourses().addAll(courses);

        return studentRepository.save(student);
    }

    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    // JPQL queries
    @GetMapping("/jpql/marks-greater-than/{marks}")
    public List<Student> getStudentsByMarksJPQL(@PathVariable double marks) {
        return studentRepository.findStudentsWithMarksGreaterThan(marks);
    }

    @GetMapping("/jpql/department/{department}")
    public List<Student> getStudentsByDepartmentJPQL(@PathVariable String department) {
        return studentRepository.findStudentsByDepartmentJPQL(department);
    }
}
