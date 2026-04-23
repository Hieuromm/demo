package com.example.Round2.repository;

import com.example.Round2.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository  extends JpaRepository<Author, Long> { }
