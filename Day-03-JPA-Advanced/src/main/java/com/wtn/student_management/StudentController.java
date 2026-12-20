package com.wtn.student_management;

import com.wtn.student_management.model.Student;
import com.wtn.student_management.repository.StudentRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;

import java.util.List;

import com.wtn.student_management.model.Department;
import com.wtn.student_management.repository.DepartmentRepository;

import com.wtn.student_management.model.Course;
import com.wtn.student_management.repository.CourseRepository;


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
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody Student updatedStudent) {

        return studentRepository.findById(id).map(student -> {
            student.setStudentName(updatedStudent.getStudentName());
            student.setDepartment(updatedStudent.getDepartment());
            student.setEmail(updatedStudent.getEmail());
            student.setMarks(updatedStudent.getMarks());

            return ResponseEntity.ok(studentRepository.save(student));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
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

    @GetMapping("/page")
public Page<Student> getStudentsWithPagination(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    Pageable pageable = PageRequest.of(page, size);
    return studentRepository.findAll(pageable);
}

@GetMapping("/sort/name")
public List<Student> sortByName() {
    return studentRepository.findAll(
            org.springframework.data.domain.Sort.by("studentName")
    );
}

@GetMapping("/sort/marks")
public List<Student> sortByMarks() {
    return studentRepository.findAll(
            org.springframework.data.domain.Sort.by("marks")
    );
}

@GetMapping("/sort/marks/descending")
public List<Student> sortByMarksDescending() {
    return studentRepository.findAll(
            Sort.by(Sort.Direction.DESC, "marks")
    );
}
@PostMapping("/with-address")
public Student addStudentWithAddress(@RequestBody Student student) {
    return studentRepository.save(student);
}

@PostMapping("/department-with-students")
public Department addDepartmentWithStudents(@RequestBody Department department) {

    for (Student student : department.getStudents()) {
        student.setDepartmentEntity(department);
    }

    return departmentRepository.save(department);
}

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

@GetMapping("/jpql/marks-greater-than/{marks}")
public List<Student> getStudentsByMarksJPQL(@PathVariable double marks) {
    return studentRepository.findStudentsWithMarksGreaterThan(marks);
}

@GetMapping("/jpql/department/{department}")
public List<Student> getStudentsByDepartmentJPQL(@PathVariable String department) {
    return studentRepository.findStudentsByDepartmentJPQL(department);
}

}