package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemJpaRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrderId(Long orderId);


    //c
//    boolean  canReview(String username,Integer bookId,Long orderItemId);
}
