package com.tvs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tvs.entity.Author;
import com.tvs.repository.AuthorRepository;

@RestController
@RequestMapping("/api/v1")
public class AuthorController {

	@Autowired
	AuthorRepository authorRepository;
	
	
	 // Create author (with or without books)
    @PostMapping("/authors")
    public Author addAuthor(@RequestBody Author author) {
        return authorRepository.save(author);
    }

    // Get all authors
    @GetMapping("/authors")
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // Get author by id
    @GetMapping("/authors/{id}")
    public Author getAuthor(@PathVariable int id) {
        return authorRepository.findById(id).orElse(null);
    }
}
