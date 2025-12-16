package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ImageJpaRepository extends JpaRepository<Image,Integer> {
    List<Image>findByBookId(Integer bookId);
}
