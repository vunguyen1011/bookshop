package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.ENUM.OrderStatus;
import com.thanglong.project.domain.model.OrderModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    OrderModel save(OrderModel order);
    Optional<OrderModel> findById(Long id);
    List<OrderModel> findAll();
    void deleteById(Long id);
    List<OrderModel> findByUsername(String username);
    List<OrderModel> findByStatus(String status);
    Page<OrderModel>  findAll(Pageable pageable);
    Page<OrderModel> findByUsername(String username, Pageable pageable);
    Page<OrderModel> findByUsernameAndStatus(String username, OrderStatus status, Pageable pageable);
    Page<OrderModel> findByStatus(OrderStatus status, Pageable pageable);
}
