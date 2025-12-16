package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.OrderItemModel;

import java.util.List;
import java.util.Optional;

public interface OrderItemRepository {
    OrderItemModel save(OrderItemModel orderItem);
    Optional<OrderItemModel> findById(Long id);
    List<OrderItemModel> findAll();
    List<OrderItemModel> findByOrderId(Long orderId);
    void deleteById(Long id);
    List<OrderItemModel> saveAll(List<OrderItemModel> orderItems);
//    boolean canComment(String username,Integer bookId);
}
