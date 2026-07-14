package com.example.librarymanagement.service;

import com.example.librarymanagement.entity.Student;
import com.example.librarymanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student addStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student student) {

        Student existing = repository.findById(id).orElse(null);

        if (existing != null) {

            existing.setName(student.getName());
            existing.setEmail(student.getEmail());
            existing.setPhone(student.getPhone());
            existing.setDepartment(student.getDepartment());
            existing.setYear(student.getYear());

            return repository.save(existing);
        }

        return null;
    }

    public String deleteStudent(Long id) {

        repository.deleteById(id);

        return "Student Deleted Successfully";
    }

    public List<Student> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Student> searchByDepartment(String department) {
        return repository.findByDepartmentContainingIgnoreCase(department);
    }

    public Student searchByEmail(String email) {
        return repository.findByEmail(email);
    }
}