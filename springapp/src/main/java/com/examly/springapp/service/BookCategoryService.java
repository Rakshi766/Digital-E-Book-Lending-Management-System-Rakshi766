package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface BookCategoryService {
    BookCategory save(BookCategory bookCategory);
    List<BookCategory> findAll();
    Optional<BookCategory> findById(Long id);
    void deleteById(Long id);
    Page<BookCategory> findAll(Pageable pageable);
}