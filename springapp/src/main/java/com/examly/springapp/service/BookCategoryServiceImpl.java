package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepo bookCategoryRepo;

    @Override
    public BookCategory save(BookCategory bookCategory) {
        return bookCategoryRepo.save(bookCategory);
    }

    @Override
    public List<BookCategory> findAll() {
        return bookCategoryRepo.findAll();
    }

    @Override
    public Optional<BookCategory> findById(Long id) {
        return bookCategoryRepo.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        bookCategoryRepo.deleteById(id);
    }

    @Override
    public Page<BookCategory> findAll(Pageable pageable) {
        return bookCategoryRepo.findAll(pageable);
    }
}