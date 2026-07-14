package com.example.librarymanagement.controller;

import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return service.getBookById(id);
    }
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,
                           @RequestBody Book book) {
        return service.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        return service.deleteBook(id);
    }

    @GetMapping("/title/{title}")
    public List<Book> searchByTitle(@PathVariable String title) {
        return service.searchByTitle(title);
    }
    @GetMapping("/author/{author}")
    public List<Book> searchByAuthor(@PathVariable String author) {
        return service.searchByAuthor(author);
    }
    @GetMapping("/category/{category}")
    public List<Book> searchByCategory(@PathVariable String category) {
        return service.searchByCategory(category);
    }
}