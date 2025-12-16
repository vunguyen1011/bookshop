package com.thanglong.project.infrastructure.Impl;

import com.thanglong.project.domain.model.CategoryModel;
import com.thanglong.project.domain.repository.CategoryRepository;
import com.thanglong.project.infrastructure.Entity.Category;
import com.thanglong.project.infrastructure.Mapper.CategoryMapper;
import com.thanglong.project.infrastructure.repository.CategoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class CategoryRepositoryImpl implements CategoryRepository {
    private final CategoryJpaRepository categoryJpaRepository;
    private final CategoryMapper categoryMapper;


    @Override
    public boolean existsByName(String name) {
        return categoryJpaRepository.existsByName(name);
    }

    @Override
    public CategoryModel save(CategoryModel categoryModel) {
        Category categoryEntity = categoryMapper.toEntity(categoryModel);
        Category savedEntity = categoryJpaRepository.save(categoryEntity);
        return categoryMapper.toModel(savedEntity);
    }

    @Override
    public Optional<CategoryModel> findById(Integer categoryId) {
        Optional<Category> entityOptional = categoryJpaRepository.findById(categoryId);
        return entityOptional.map(categoryMapper::toModel);
    }

    @Override
    public List<CategoryModel> findAll() {
        List<Category> entities = categoryJpaRepository.findAll();
        return entities.stream()
                .map(categoryMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(Integer categoryId) {
        return categoryJpaRepository.existsById(categoryId);
    }

    @Override
    public void deleteById(Integer categoryId) {
        categoryJpaRepository.deleteById(categoryId);
    }

    @Override
    public List<CategoryModel> findAllById(Collection<Integer> categoryIds) {
        List<Category> entities = categoryJpaRepository.findAllById(categoryIds);
        return entities.stream()
                .map(categoryMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public List<CategoryModel> getByParentId(Integer categoryId) {
        return categoryJpaRepository.findByParentId(categoryId).stream()
                .map(categoryMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByParentId(Integer categoryId) {
        return categoryJpaRepository.existsByParentId(categoryId);
    }
}