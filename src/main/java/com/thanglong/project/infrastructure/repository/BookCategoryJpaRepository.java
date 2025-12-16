package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.BookCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface BookCategoryJpaRepository extends JpaRepository<BookCategory, Long> {

    List<BookCategory> findByBookId(Integer bookId);
    List<BookCategory> findByCategoryId(Integer categoryId);

    @Transactional
    void deleteByBookId(Integer bookId);
    void deleteByCategoryId(Integer categoryId);
    void deleteByBookIdAndCategoryId(Integer bookId, Integer categoryId);

    boolean existsByBookIdAndCategoryId(Integer bookId, Integer categoryId);
}