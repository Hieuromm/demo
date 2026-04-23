package com.example.Round2.controller;

import com.example.Round2.dto.ReviewRequest;
import com.example.Round2.entity.Book;
import com.example.Round2.entity.Review;
import com.example.Round2.repository.BookRepository;
import com.example.Round2.repository.ReviewRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private BookRepository bookRepository;

    @GetMapping
    public List<Review> getAll() {
        return reviewRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> createReview(@Valid @RequestBody ReviewRequest request) {

        Optional<Book> bookOptional = bookRepository.findByTitle(request.getBookTitle());

        if (bookOptional.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Không tìm thấy sách: " + request.getBookTitle());
        }

        Review review = new Review();
        review.setReviewContent(request.getReviewContent());
        review.setBook(bookOptional.get());

        Review saved = reviewRepository.save(review);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateReview(
            @PathVariable Long id,
            @RequestBody ReviewRequest request
    ) {

        Optional<Review> reviewOptional = reviewRepository.findById(id);

        if (reviewOptional.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Không tìm thấy review id = " + id);
        }

        Review review = reviewOptional.get();

        if (request.getReviewContent() != null) {
            review.setReviewContent(request.getReviewContent());
        }

        Review updated = reviewRepository.save(review);

        return ResponseEntity.ok(updated);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReview(@PathVariable Long id) {

        Optional<Review> reviewOptional = reviewRepository.findById(id);

        if (reviewOptional.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Không tìm thấy review id = " + id);
        }

        reviewRepository.deleteById(id);

        return ResponseEntity.ok("Xóa thành công review id = " + id);
    }
}