package com.tvs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tvs.entity.Author;

public interface AuthorRepository extends JpaRepository<Author, Integer> {

}
