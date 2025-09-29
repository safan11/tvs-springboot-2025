package com.tvs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tvs.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {

}
