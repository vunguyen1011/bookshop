package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.domain.model.OrderItemModel;
import com.thanglong.project.domain.repository.OrderItemRepository;
import com.thanglong.project.infrastructure.Entity.OrderItem;
import com.thanglong.project.infrastructure.Mapper.OrderItemMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class OrderItemRepositoryImpl implements OrderItemRepository {

    private final OrderItemJpaRepository orderItemJpaRepository;
    private final OrderItemMapper orderItemMapper;

    @Override
    public OrderItemModel save(OrderItemModel orderItemModel) {
        OrderItem entity = orderItemMapper.toEntity(orderItemModel);
        OrderItem saved = orderItemJpaRepository.save(entity);
        return orderItemMapper.toModel(saved);
    }

    @Override
    public Optional<OrderItemModel> findById(Long id) {
        return orderItemJpaRepository.findById(id)
                .map(orderItemMapper::toModel);
    }

    @Override
    public List<OrderItemModel> findAll() {
        return orderItemJpaRepository.findAll()
                .stream()
                .map(orderItemMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderItemModel> findByOrderId(Long orderId) {
        return orderItemJpaRepository.findByOrderId(orderId)
                .stream()
                .map(orderItemMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        orderItemJpaRepository.deleteById(id);
    }

    @Override
    public List<OrderItemModel> saveAll(List<OrderItemModel> orderItems) {
        List<OrderItem> entitiesToSave = orderItems.stream()
                .map(orderItemMapper::toEntity)
                .collect(Collectors.toList());
        List<OrderItem> savedEntities = orderItemJpaRepository.saveAll(entitiesToSave);
        return savedEntities.stream()
                .map(orderItemMapper::toModel)
                .collect(Collectors.toList());
    }
}
