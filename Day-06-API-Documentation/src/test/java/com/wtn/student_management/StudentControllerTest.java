package com.wtn.student_management;

import com.wtn.student_management.model.Student;
import com.wtn.student_management.repository.StudentRepository;
import com.wtn.student_management.repository.DepartmentRepository;
import com.wtn.student_management.repository.CourseRepository;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentRepository studentRepository;

    @MockitoBean
    private DepartmentRepository departmentRepository;

    @MockitoBean
    private CourseRepository courseRepository;

    @Test
    void testGetAllStudents() throws Exception {
        Student student = new Student(
                1L, "Arjun", "CSE", "arjun@gmail.com", 85.0);

        when(studentRepository.findAll()).thenReturn(List.of(student));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentName").value("Arjun"));
    }

    @Test
    void testGetStudentById() throws Exception {
        Student student = new Student(
                1L, "Arjun", "CSE", "arjun@gmail.com", 85.0);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value(1))
                .andExpect(jsonPath("$.studentName").value("Arjun"));
    }

    @Test
    void testAddStudent() throws Exception {
        Student student = new Student(
                null, "Arjun", "CSE", "arjun@gmail.com", 85.0);

        Student savedStudent = new Student(
                1L, "Arjun", "CSE", "arjun@gmail.com", 85.0);

        when(studentRepository.existsByEmail("arjun@gmail.com"))
                .thenReturn(false);

        when(studentRepository.save(any(Student.class)))
                .thenReturn(savedStudent);

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
    {
        "studentName": "Arjun",
        "department": "CSE",
        "email": "arjun@gmail.com",
        "marks": 85.0
    }
    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentName").value("Arjun"));
    }

    @Test
    void testDeleteStudent() throws Exception {
        Student student = new Student(
                1L, "Arjun", "CSE", "arjun@gmail.com", 85.0);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        mockMvc.perform(delete("/students/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Student deleted successfully"));

        verify(studentRepository).delete(student);
    }
}