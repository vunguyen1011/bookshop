package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.BookModel;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
    BookModel save(BookModel bookModel);

    Optional<BookModel> findById(Integer id);

    List<BookModel> findAll();
    List<BookModel> findAllById(List<Integer> ids);
    boolean existsById(Integer id);

    void deleteById(Integer id);
    void deleteByBrandId(Integer brandId);

    List<BookModel> findByCategoryId(Integer categoryId);
    Optional<BookModel> findByTitle(String title);
    List<BookModel> serachBooks(String keyword);
}
