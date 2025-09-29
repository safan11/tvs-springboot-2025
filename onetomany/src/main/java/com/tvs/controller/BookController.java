package com.tvs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.tvs.entity.Author;
import com.tvs.entity.Book;
import com.tvs.repository.AuthorRepository;
import com.tvs.repository.BookRepository;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    // Add book to existing author
    @PostMapping("/books/{authorId}")
    public Book addBookToAuthor(@PathVariable int authorId, @RequestBody Book book) {
        Author author = authorRepository.findById(authorId).orElse(null);
        if (author != null) {
            book.setAuthor(author); // foreign key set
            return bookRepository.save(book);
        }
        return null;
    }

    // Get all books
    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}