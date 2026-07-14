package com.example.librarymanagement.controller;

import com.example.librarymanagement.entity.Borrow;
import com.example.librarymanagement.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    @Autowired
    private BorrowService service;
    @PostMapping
    public Borrow issueBook(@RequestBody Borrow borrow) {
        return service.issueBook(borrow);
    }
    @PutMapping("/return/{id}")
    public Borrow returnBook(@PathVariable Long id) {
        return service.returnBook(id);
    }
    @GetMapping
    public List<Borrow> getAllBorrowRecords() {
        return service.getAllBorrowRecords();
    }
    @GetMapping("/{id}")
    public Borrow getBorrowById(@PathVariable Long id) {
        return service.getBorrowById(id);
    }
    @GetMapping("/student/{studentId}")
    public List<Borrow> getBorrowHistory(@PathVariable Long studentId) {
        return service.getBorrowHistory(studentId);
    }
    @GetMapping("/status/{status}")
    public List<Borrow> getBorrowByStatus(@PathVariable String status) {
        return service.getBorrowByStatus(status);
    }
    @DeleteMapping("/{id}")
    public String deleteBorrow(@PathVariable Long id) {
        return service.deleteBorrow(id);
    }
}