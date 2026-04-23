package com.example.Round2.controller;

import com.example.Round2.entity.Book;
import com.example.Round2.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    @Autowired
    private BookRepository repo;

    @GetMapping
    public List<Book> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Book create(@Valid @RequestBody Book book) {
        return repo.save(book);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @Valid @RequestBody Book newBook) {

        Book existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sách với id: " + id));

        existing.setTitle(newBook.getTitle());

        // ⚠️ Quan trọng: set lại author
        if (newBook.getAuthor() != null) {
            existing.setAuthor(newBook.getAuthor());
        }

        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        if (!repo.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sách để xóa!");
        }

        repo.deleteById(id);
    }
}