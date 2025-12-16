package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryJpaRepository extends JpaRepository<Category, Integer> {
    boolean existsByName(String name);
    List<Category> findByParentId(Integer id);
    boolean existsByParentId(Integer parentId);
}
