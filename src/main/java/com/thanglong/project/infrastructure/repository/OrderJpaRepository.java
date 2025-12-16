package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.domain.ENUM.OrderStatus;
import com.thanglong.project.infrastructure.Entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderJpaRepository extends JpaRepository<Order, Long> {
    List<Order> findByUsername(String username);
    List<Order> findByStatus(OrderStatus status);
    Page<Order> findByUsername(String username, Pageable pageable);
    Page<Order> findByUsernameAndStatus(String username, OrderStatus status, Pageable pageable);
    Page<Order> findByStatus(OrderStatus status, Pageable pageable);
}
