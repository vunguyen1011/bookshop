package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.ReviewModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ReviewRepository {

    ReviewModel save(ReviewModel review);

    Optional<ReviewModel> findById(Long id);

    Page<ReviewModel> findAll(Pageable pageable);

    void deleteById(Long id);

    Page<ReviewModel> findByBookId(Integer bookId, Pageable pageable);
    boolean existsByOrderItemId(Long orderItemId);
}
