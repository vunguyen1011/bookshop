package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.BookCategoryModel;
import com.thanglong.project.domain.model.CategoryModel;

import java.util.List;

public interface BookCategoryRepository {

    void linkCategoriesToBook(Integer bookId, List<CategoryModel> categories);


    List<CategoryModel> findCategoriesByBookId(Integer bookId);


    void unlinkAllCategoriesFromBook(Integer bookId);

    List<BookCategoryModel> findByCategoryId(Integer categoryId);
    void deleteByBookId(Integer  bookId);
     void deleteByCategoryId(Integer categoryId);
     void addCategoryToBook(Integer bookId, Integer categoryId);
}