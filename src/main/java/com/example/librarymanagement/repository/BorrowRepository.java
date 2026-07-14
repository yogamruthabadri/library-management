package com.example.librarymanagement.repository;

import com.example.librarymanagement.entity.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {

    List<Borrow> findByStudentId(Long studentId);

    List<Borrow> findByStatus(String status);
}