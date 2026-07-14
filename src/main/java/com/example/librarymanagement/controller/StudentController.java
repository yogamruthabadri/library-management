package com.example.librarymanagement.controller;

import com.example.librarymanagement.entity.Student;
import com.example.librarymanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        return service.deleteStudent(id);
    }

    @GetMapping("/name/{name}")
    public List<Student> searchByName(@PathVariable String name) {
        return service.searchByName(name);
    }

    @GetMapping("/department/{department}")
    public List<Student> searchByDepartment(@PathVariable String department) {
        return service.searchByDepartment(department);
    }

    @GetMapping("/email/{email}")
    public Student searchByEmail(@PathVariable String email) {
        return service.searchByEmail(email);
    }
}
