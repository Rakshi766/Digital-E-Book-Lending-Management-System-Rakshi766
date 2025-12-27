package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryRepo bookCategoryRepo;

    @PostMapping
    public ResponseEntity<BookCategory> addCategory(@RequestBody BookCategory category) {
        if (category == null || category.getCategoryName() == null) {
            return ResponseEntity.badRequest().build();
        }
        BookCategory saved = bookCategoryRepo.save(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BookCategory>> getAllCategories() {
        List<BookCategory> categories = bookCategoryRepo.findAll();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        Optional<BookCategory> category = bookCategoryRepo.findById(id);
        if (category.isPresent()) {
            return ResponseEntity.ok(category.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book category not found with id: " + id);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> updateCategory(@PathVariable Long id, @RequestBody BookCategory category) {
        return bookCategoryRepo.findById(id)
                .map(existing -> {
                    existing.setCategoryName(category.getCategoryName());
                    BookCategory updated = bookCategoryRepo.save(existing);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        if (bookCategoryRepo.existsById(id)) {
            bookCategoryRepo.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> getCategoriesWithPagination(
            @PathVariable int page, @PathVariable int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BookCategory> categories = bookCategoryRepo.findAll(pageable);
        return ResponseEntity.ok(categories);
    }
}