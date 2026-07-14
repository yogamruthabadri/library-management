package com.example.librarymanagement.repository;

import com.example.librarymanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByNameContainingIgnoreCase(String name);

    List<Student> findByDepartmentContainingIgnoreCase(String department);

    Student findByEmail(String email);
}