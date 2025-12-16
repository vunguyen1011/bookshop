package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.CategoryModel;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public interface CategoryRepository {
    boolean existsByName(String name);

    CategoryModel save(CategoryModel categoryModel);

    Optional<CategoryModel> findById(Integer categoryId);

    List<CategoryModel> findAll();

    boolean existsById(Integer categoryId);
    List<CategoryModel> findAllById(Collection<Integer> categoryIds);
    void deleteById(Integer categoryId);
    List<CategoryModel> getByParentId(Integer categoryId);
    boolean existsByParentId(Integer categoryId);
}
