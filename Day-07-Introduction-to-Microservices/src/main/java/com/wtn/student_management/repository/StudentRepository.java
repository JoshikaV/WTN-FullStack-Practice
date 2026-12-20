package com.wtn.student_management.repository;

import com.wtn.student_management.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByDepartment(String department);

    List<Student> findByStudentName(String studentName);

    List<Student> findByMarksGreaterThan(double marks);

    Page<Student> findAll(Pageable pageable);

@Query("SELECT s FROM Student s WHERE s.marks > :marks")
List<Student> findStudentsWithMarksGreaterThan(@Param("marks") double marks);

@Query("SELECT s FROM Student s WHERE s.department = :department")
List<Student> findStudentsByDepartmentJPQL(@Param("department") String department);

boolean existsByEmail(String email);

}