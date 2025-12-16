package com.thanglong.project.infrastructure.Impl;

import com.thanglong.project.domain.ENUM.OrderStatus;
import com.thanglong.project.domain.model.OrderModel;
import com.thanglong.project.domain.repository.OrderRepository;
import com.thanglong.project.infrastructure.Entity.Order;
import com.thanglong.project.infrastructure.Mapper.OrderMapper;
import com.thanglong.project.infrastructure.repository.OrderJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryImpl implements OrderRepository {

    private final OrderMapper orderMapper;
    private final OrderJpaRepository orderJpaRepository;

    @Override
    public OrderModel save(OrderModel orderModel) {
        Order entity = orderMapper.toEntity(orderModel);
        Order saved = orderJpaRepository.save(entity);
        return orderMapper.toModel(saved);
    }

    @Override
    public Optional<OrderModel> findById(Long id) {
        return orderJpaRepository.findById(id)
                .map(orderMapper::toModel);
    }

    @Override
    public List<OrderModel> findAll() {
        return orderJpaRepository.findAll()
                .stream()
                .map(orderMapper::toModel)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        orderJpaRepository.deleteById(id);
    }

    @Override
    public List<OrderModel> findByUsername(String username) {
        return orderJpaRepository.findByUsername(username)
                .stream()
                .map(orderMapper::toModel)
                .toList();
    }

    @Override
    public List<OrderModel> findByStatus(String status) {
        OrderStatus orderStatus;
        try {
            orderStatus = OrderStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid order status: " + status);
        }

        return orderJpaRepository.findByStatus(orderStatus)
                .stream()
                .map(orderMapper::toModel)
                .toList();
    }


    @Override
    public Page<OrderModel> findByUsername(String username, Pageable pageable) {
        Page<Order> page = orderJpaRepository.findByUsername(username, pageable);
        return page.map(orderMapper::toModel);
    }

    @Override
    public Page<OrderModel> findByUsernameAndStatus(String username, OrderStatus status, Pageable pageable) {
        Page<Order> page = orderJpaRepository.findByUsernameAndStatus(username, status, pageable);
        return page.map(orderMapper::toModel);
    }

    @Override
    public Page<OrderModel> findByStatus(OrderStatus status, Pageable pageable) {
        Page<Order> page = orderJpaRepository.findByStatus(status, pageable);
        return page.map(orderMapper::toModel);
    }

    @Override
    public Page<OrderModel> findAll(Pageable pageable) {
        Page<Order>  orders=orderJpaRepository.findAll(pageable);
        return orders.map(orderMapper::toModel);
    }
}
