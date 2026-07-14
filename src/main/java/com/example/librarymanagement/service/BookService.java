package com.example.librarymanagement.service;

import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    public Book addBook(Book book) {
        return repository.save(book);
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book getBookById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Book updateBook(Long id, Book book) {

        Book existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(book.getTitle());
            existing.setAuthor(book.getAuthor());
            existing.setCategory(book.getCategory());
            existing.setIsbn(book.getIsbn());
            existing.setPrice(book.getPrice());
            existing.setQuantity(book.getQuantity());
            existing.setAvailableCopies(book.getAvailableCopies());

            return repository.save(existing);
        }

        return null;
    }
    public String deleteBook(Long id) {

        repository.deleteById(id);

        return "Book Deleted Successfully";
    }
    public List<Book> searchByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }
    public List<Book> searchByAuthor(String author) {
        return repository.findByAuthorContainingIgnoreCase(author);
    }
    public List<Book> searchByCategory(String category) {
        return repository.findByCategoryContainingIgnoreCase(category);
    }

}

