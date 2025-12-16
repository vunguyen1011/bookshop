package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewJpaRepository extends JpaRepository<Review, Long> {

    // Lấy review của một sách, có phân trang
    Page<Review> findByBookId(Integer bookId, Pageable pageable);
    boolean existsByOrderItemId(Long orderItemId);


}
