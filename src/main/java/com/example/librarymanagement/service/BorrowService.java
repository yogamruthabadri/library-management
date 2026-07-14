package com.example.librarymanagement.service;

import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.entity.Borrow;
import com.example.librarymanagement.repository.BookRepository;
import com.example.librarymanagement.repository.BorrowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    @Autowired
    private BookRepository bookRepository;

    // Issue Book
    public Borrow issueBook(Borrow borrow) {

        Book book = bookRepository.findById(borrow.getBookId()).orElse(null);

        if (book == null) {
            return null;
        }

        if (book.getAvailableCopies() <= 0) {
            return null;
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        borrow.setStatus("Borrowed");

        return borrowRepository.save(borrow);
    }

    // Return Book
    public Borrow returnBook(Long id) {

        Borrow borrow = borrowRepository.findById(id).orElse(null);

        if (borrow == null) {
            return null;
        }

        Book book = bookRepository.findById(borrow.getBookId()).orElse(null);

        if (book != null) {
            book.setAvailableCopies(book.getAvailableCopies() + 1);
            bookRepository.save(book);
        }

        borrow.setStatus("Returned");

        return borrowRepository.save(borrow);
    }
    
    public List<Borrow> getAllBorrowRecords() {
        return borrowRepository.findAll();
    }
    public Borrow getBorrowById(Long id) {
        return borrowRepository.findById(id).orElse(null);
    }
    public List<Borrow> getBorrowHistory(Long studentId) {
        return borrowRepository.findByStudentId(studentId);
    }
    public List<Borrow> getBorrowByStatus(String status) {
        return borrowRepository.findByStatus(status);
    }
    public String deleteBorrow(Long id) {

        borrowRepository.deleteById(id);

        return "Borrow Record Deleted Successfully";
    }
}
