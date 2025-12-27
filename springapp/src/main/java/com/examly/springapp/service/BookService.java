package com.examly.springapp.service;

import com.examly.springapp.model.Book;
import java.util.List;
import java.util.Optional;

public interface BookService {
    Book save(Book book);
    List<Book> findAll();
    Optional<Book> findById(Long id);
    void deleteById(Long id);
    List<Book> findByBookCategoryCategoryName(String categoryName);
    List<Book> findByTitle(String title);
}