package com.wtn.student_management.service;

import com.wtn.student_management.model.Student;
import com.wtn.student_management.repository.StudentRepository;
import com.wtn.student_management.exception.StudentNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    // Test 1: Create student
    @Test
    void testCreateStudent() {
        Student student = new Student(
                1L, "Arjun", "CSE", "arjun@gmail.com", 85.0);

        when(studentRepository.save(student)).thenReturn(student);

        Student result = studentService.createStudent(student);

        assertEquals("Arjun", result.getStudentName());
        verify(studentRepository, times(1)).save(student);
    }

    // Test 2: Retrieve student
    @Test
    void testGetStudentById() {
        Student student = new Student(
                1L, "Arjun", "CSE", "arjun@gmail.com", 85.0);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertEquals(1L, result.getStudentId());
        assertEquals("Arjun", result.getStudentName());
        verify(studentRepository).findById(1L);
    }

    // Test 3: Student not found
    @Test
    void testGetStudentByIdNotFound() {
        when(studentRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class,
                () -> studentService.getStudentById(99L));

        verify(studentRepository).findById(99L);
    }

    // Test 4: Delete student
    @Test
    void testDeleteStudent() {
        Student student = new Student(
                1L, "Arjun", "CSE", "arjun@gmail.com", 85.0);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        studentService.deleteStudent(1L);

        verify(studentRepository).findById(1L);
        verify(studentRepository).delete(student);
    }
}