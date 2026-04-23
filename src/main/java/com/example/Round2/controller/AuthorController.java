package com.example.Round2.controller;

import com.example.Round2.entity.Author;
import com.example.Round2.repository.AuthorRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@CrossOrigin(origins = "*")
public class AuthorController {

    @Autowired
    private AuthorRepository repo;

    @GetMapping
    public List<Author> getALL(){
        return repo.findAll();
    }

    @PostMapping
    public Author create(@Valid @RequestBody Author author) {
        return repo.save(author);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Author> update(@PathVariable Long id, @Valid @RequestBody Author authorDetails) {
        return repo.findById(id)
                .map(author -> {
                    author.setName(authorDetails.getName());
                    Author updatedAuthor = repo.save(author);
                    return ResponseEntity.ok(updatedAuthor);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        return repo.findById(id)
                .map(author -> {
                    repo.delete(author);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}