package com.thanglong.project.infrastructure.Impl;

import com.thanglong.project.domain.model.BookCategoryModel;
import com.thanglong.project.domain.model.CategoryModel;
import com.thanglong.project.domain.repository.BookCategoryRepository;
import com.thanglong.project.domain.repository.CategoryRepository; // Cần thiết để tìm Category Entity
import com.thanglong.project.infrastructure.Entity.BookCategory;
import com.thanglong.project.infrastructure.Mapper.BookCategoryMapper;
import com.thanglong.project.infrastructure.repository.BookCategoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class BookCategoryRepositoryImpl implements BookCategoryRepository {

    private final BookCategoryJpaRepository jpaRepository;
    private final CategoryRepository categoryRepository;
    private final BookCategoryMapper bookCategoryMapper;

    @Override
    @Transactional
    public void linkCategoriesToBook(Integer bookId, List<CategoryModel> categories) {
        if(categories == null || categories.isEmpty()) return;
        for (CategoryModel category : categories) {

            BookCategory link = new BookCategory(null, bookId, category.getId());
            jpaRepository.save(link);
        }
    }

    @Override
    public List<CategoryModel> findCategoriesByBookId(Integer bookId) {
        List<BookCategory> links = jpaRepository.findByBookId(bookId);
        List<Integer> categoryIds = links.stream()
                .map(BookCategory::getCategoryId)
                .collect(Collectors.toList());

        return categoryRepository.findAllById(categoryIds);
    }
    @Override
    @Transactional
    public void unlinkAllCategoriesFromBook(Integer bookId) {
        jpaRepository.deleteByBookId(bookId);
    }

    @Override
    public List<BookCategoryModel> findByCategoryId(Integer categoryId) {
        return jpaRepository.findByCategoryId(categoryId).stream()
                .map(bookCategoryMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteByBookId(Integer bookId) {
        jpaRepository.deleteByBookId(bookId);
    }

    @Override
    public void deleteByCategoryId(Integer categoryId) {
        jpaRepository.deleteByCategoryId(categoryId);
    }

    @Override
    public void addCategoryToBook(Integer bookId, Integer categoryId) {
        boolean exists = jpaRepository.existsByBookIdAndCategoryId(bookId, categoryId);
        if (!exists) {
            BookCategory link = new BookCategory(null, bookId, categoryId);
            jpaRepository.save(link);
        }
    }

}